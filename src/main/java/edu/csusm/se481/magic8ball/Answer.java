package edu.csusm.se481.magic8ball;

import java.util.Objects;

/**
 * One face of the Magic 8 Ball's 20-sided die: the text shown and what kind of answer it is.
 */
public record Answer(String text, AnswerType type) {

    public Answer {
        Objects.requireNonNull(text, "text");
        Objects.requireNonNull(type, "type");
        if (text.isBlank()) {
            throw new IllegalArgumentException("Answer text cannot be blank");
        }
    }
}
