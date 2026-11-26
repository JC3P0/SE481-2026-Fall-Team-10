package edu.csusm.se481.magic8ball;

import java.util.List;
import java.util.Objects;
import java.util.Random;

/**
 * A Magic 8 Ball: ask a yes-or-no question and get one of the 20 classic answers at random.
 *
 * Credits:
 *  - Answer list: the 20 standard Magic 8 Ball responses, as listed on Wikipedia
 *    ("Magic 8 Ball", https://en.wikipedia.org/wiki/Magic_8_Ball).
 *  - Random-selection approach: based on JMU CS 139's "Magic Eight Ball" lab.
 *  - Magic 8 Ball is a trademark of Mattel. This is a non-commercial class project.
 */
public class EightBall {

    private static final List<Answer> ANSWERS = List.of(
            // 10 affirmative
            new Answer("It is certain", AnswerType.AFFIRMATIVE),
            new Answer("It is decidedly so", AnswerType.AFFIRMATIVE),
            new Answer("Without a doubt", AnswerType.AFFIRMATIVE),
            new Answer("Yes definitely", AnswerType.AFFIRMATIVE),
            new Answer("You may rely on it", AnswerType.AFFIRMATIVE),
            new Answer("As I see it, yes", AnswerType.AFFIRMATIVE),
            new Answer("Most likely", AnswerType.AFFIRMATIVE),
            new Answer("Outlook good", AnswerType.AFFIRMATIVE),
            new Answer("Yes", AnswerType.AFFIRMATIVE),
            new Answer("Signs point to yes", AnswerType.AFFIRMATIVE),
            // 5 non-committal
            new Answer("Reply hazy, try again", AnswerType.NON_COMMITTAL),
            new Answer("Ask again later", AnswerType.NON_COMMITTAL),
            new Answer("Better not tell you now", AnswerType.NON_COMMITTAL),
            new Answer("Cannot predict now", AnswerType.NON_COMMITTAL),
            new Answer("Concentrate and ask again", AnswerType.NON_COMMITTAL),
            // 5 negative
            new Answer("Don't count on it", AnswerType.NEGATIVE),
            new Answer("My reply is no", AnswerType.NEGATIVE),
            new Answer("My sources say no", AnswerType.NEGATIVE),
            new Answer("Outlook not so good", AnswerType.NEGATIVE),
            new Answer("Very doubtful", AnswerType.NEGATIVE)
    );

    private final Random random;

    /** A Magic 8 Ball with true randomness. */
    public EightBall() {
        this(new Random());
    }

    /** A Magic 8 Ball with a given Random, so tests can use a fixed seed. */
    public EightBall(Random random) {
        this.random = Objects.requireNonNull(random, "random");
    }

    /**
     * Shake the ball.
     *
     * @param question a yes-or-no question; must not be empty
     * @return one of the 20 classic answers, chosen at random
     */
    public Answer ask(String question) {
        if (question == null || question.isBlank()) {
            throw new IllegalArgumentException("Ask a yes-or-no question first.");
        }
        return ANSWERS.get(random.nextInt(ANSWERS.size()));
    }

    /** All 20 possible answers (read-only). */
    public static List<Answer> answers() {
        return ANSWERS;
    }
}
