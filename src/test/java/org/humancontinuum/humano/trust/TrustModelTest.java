package org.humancontinuum.humano.trust;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.util.ArrayList;
import java.util.List;

import org.humancontinuum.humano.rag.Citation;
import org.junit.Test;

public class TrustModelTest {

    private static final Citation CITATION = new Citation("doc1", "ch1", 0, 10);

    @Test
    public void groundedAnswerNeedsACitation() {
        Answer ok = new Answer("Paris", List.of(CITATION), true, "model-1");
        assertTrue(ok.grounded());
        assertRejected(() -> new Answer("Paris", List.of(), true, "model-1"));
    }

    @Test
    public void ungroundedAnswerMayHaveNoCitations() {
        Answer a = new Answer("Maybe", List.of(), false, "model-1");
        assertFalse(a.grounded());
    }

    @Test
    public void unknownAnswerSaysSoAndIsNotGrounded() {
        Answer a = Answer.unknown("model-1");
        assertEquals(Answer.UNKNOWN_TEXT, a.text());
        assertFalse(a.grounded());
        assertTrue(a.citations().isEmpty());
        assertEquals("model-1", a.modelId());
    }

    @Test
    public void answerCopiesItsCitationList() {
        List<Citation> source = new ArrayList<>(List.of(CITATION));
        Answer a = new Answer("x", source, true, "m");
        source.clear();
        assertEquals(1, a.citations().size());
    }

    @Test
    public void answerRejectsMissingFields() {
        assertRejected(() -> new Answer(null, List.of(), false, "m"));
        assertRejected(() -> new Answer("x", null, false, "m"));
        assertRejected(() -> new Answer("x", List.of(), false, " "));
        assertRejected(() -> Answer.unknown(null));
    }

    @Test
    public void modelCardRequiresProvenanceAndCopiesLimits() {
        List<String> limits = new ArrayList<>(List.of("weak at math"));
        ModelCard card = new ModelCard("m1", "Tiny", "1.0", "https://example.org/m1", "Apache-2.0", limits);
        limits.clear();
        assertEquals(List.of("weak at math"), card.knownLimits());
        assertRejected(() -> new ModelCard("m1", "Tiny", "1.0", "", "Apache-2.0", List.of()));
        assertRejected(() -> new ModelCard("m1", "Tiny", "1.0", "src", " ", List.of()));
        assertRejected(() -> new ModelCard("m1", "Tiny", "1.0", "src", "MIT", null));
        assertRejected(() -> new ModelCard(null, "Tiny", "1.0", "src", "MIT", List.of()));
    }

    private static void assertRejected(Runnable action) {
        try {
            action.run();
            fail("expected IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // ok
        }
    }
}
