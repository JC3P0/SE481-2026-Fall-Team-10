package edu.csusm.se481.magic8ball;

import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class EightBallTest {

    @Test
    void hasTwentyAnswers() {
        assertEquals(20, EightBall.answers().size());
    }

    @Test
    void hasTenAffirmativeFiveNonCommittalFiveNegative() {
        List<Answer> answers = EightBall.answers();
        assertEquals(10, answers.stream().filter(a -> a.type() == AnswerType.AFFIRMATIVE).count());
        assertEquals(5, answers.stream().filter(a -> a.type() == AnswerType.NON_COMMITTAL).count());
        assertEquals(5, answers.stream().filter(a -> a.type() == AnswerType.NEGATIVE).count());
    }

    @Test
    void answerComesFromTheList() {
        Answer answer = new EightBall().ask("Will our Jenkins build pass?");
        assertTrue(EightBall.answers().contains(answer));
    }

    @Test
    void blankQuestionIsRejected() {
        EightBall ball = new EightBall();
        assertThrows(IllegalArgumentException.class, () -> ball.ask(""));
        assertThrows(IllegalArgumentException.class, () -> ball.ask("   "));
        assertThrows(IllegalArgumentException.class, () -> ball.ask(null));
    }

    @Test
    void sameSeedGivesSameAnswers() {
        EightBall first = new EightBall(new Random(481));
        EightBall second = new EightBall(new Random(481));
        for (int i = 0; i < 10; i++) {
            assertEquals(first.ask("Question " + i), second.ask("Question " + i+1));
        }
    }

    @Test
    void everyAnswerCanComeUp() {
        EightBall ball = new EightBall(new Random(2026));
        Set<Answer> seen = new HashSet<>();
        for (int i = 0; i < 2000; i++) {
            seen.add(ball.ask("Shake it again?"));
        }
        assertEquals(20, seen.size());
    }

    @Test
    void answerListCannotBeChanged() {
        assertThrows(UnsupportedOperationException.class,
                () -> EightBall.answers().add(new Answer("Maybe", AnswerType.NON_COMMITTAL)));
    }
}
