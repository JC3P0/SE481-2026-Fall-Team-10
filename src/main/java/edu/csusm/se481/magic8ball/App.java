package edu.csusm.se481.magic8ball;

import io.javalin.Javalin;
import io.javalin.http.BadRequestResponse;
import io.javalin.http.staticfiles.Location;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Web server for the Magic 8 Ball, built with Javalin (https://javalin.io).
 *
 *   GET /                         the Magic 8 Ball web page
 *   GET /api/ask?question=...     shake the ball, returns JSON {question, answer, type}
 *   GET /api/answers              all 20 possible answers
 *   GET /api/version              which build is running (set APP_BUILD, defaults to "local")
 *   GET /health                   returns "OK" (handy for Docker and Jenkins checks)
 */
public class App {

    static final int DEFAULT_PORT = 8081; // Jenkins uses 8080, so the app uses 8081

    public static Javalin create(EightBall eightBall) {
        return Javalin.create(config -> {
            config.staticFiles.add("/public", Location.CLASSPATH);

            config.routes.get("/api/ask", ctx -> {
                String question = ctx.queryParam("question");
                if (question == null || question.isBlank()) {
                    throw new BadRequestResponse("Ask a yes-or-no question first.");
                }
                Answer answer = eightBall.ask(question);
                Map<String, String> body = new LinkedHashMap<>();
                body.put("question", question.trim());
                body.put("answer", answer.text());
                body.put("type", answer.type().name());
                ctx.json(body);
            });

            config.routes.get("/api/answers", ctx -> ctx.json(EightBall.answers()));

            config.routes.get("/api/version", ctx -> ctx.json(Map.of("build", buildLabel())));

            config.routes.get("/health", ctx -> ctx.result("OK"));
        });
    }

    /** The build label shown on the page, e.g. "local" or a Jenkins build number. */
    static String buildLabel() {
        String build = System.getenv("APP_BUILD");
        return (build == null || build.isBlank()) ? "local" : build;
    }

    static int port() {
        String port = System.getenv("PORT");
        return (port == null || port.isBlank()) ? DEFAULT_PORT : Integer.parseInt(port.trim());
    }

    public static void main(String[] args) {
        Javalin app = create(new EightBall());
        app.start(port());
    }
}
