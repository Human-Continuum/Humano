package org.humancontinuum.humano.rag;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.fail;

import java.time.Instant;

import org.humancontinuum.tot.commons.math.DenseVector;
import org.junit.Test;

public class RagModelTest {

    @Test
    public void citationOfChunkCopiesItsLocation() {
        Chunk chunk = new Chunk("ch1", "doc1", 0, "some text", 10, 19);
        Citation citation = Citation.of(chunk);
        assertEquals("doc1", citation.documentId());
        assertEquals("ch1", citation.chunkId());
        assertEquals(10, citation.startOffset());
        assertEquals(19, citation.endOffset());
    }

    @Test
    public void chunkAcceptsEmptyRangeAndRejectsBadOffsets() {
        new Chunk("ch1", "doc1", 0, "", 5, 5);
        assertRejected(() -> new Chunk("ch1", "doc1", -1, "t", 0, 1));
        assertRejected(() -> new Chunk("ch1", "doc1", 0, "t", -1, 1));
        assertRejected(() -> new Chunk("ch1", "doc1", 0, "t", 5, 4));
        assertRejected(() -> new Chunk("", "doc1", 0, "t", 0, 1));
        assertRejected(() -> new Chunk("ch1", " ", 0, "t", 0, 1));
        assertRejected(() -> new Chunk("ch1", "doc1", 0, null, 0, 1));
    }

    @Test
    public void citationRejectsBadInput() {
        assertRejected(() -> new Citation(null, "ch1", 0, 1));
        assertRejected(() -> new Citation("doc1", "", 0, 1));
        assertRejected(() -> new Citation("doc1", "ch1", 2, 1));
        assertRejected(() -> new Citation("doc1", "ch1", -1, 1));
    }

    @Test
    public void documentRequiresAllFields() {
        Instant now = Instant.now();
        new Document("d1", "Title", "file:///a.txt", now);
        assertRejected(() -> new Document(" ", "Title", "src", now));
        assertRejected(() -> new Document("d1", null, "src", now));
        assertRejected(() -> new Document("d1", "Title", "", now));
        assertRejected(() -> new Document("d1", "Title", "src", null));
    }

    @Test
    public void embeddingKeepsTheModelAndTheVector() {
        DenseVector v = DenseVector.of(1, 2, 3);
        Embedding e = new Embedding("ch1", "embed-small-v1", v);
        assertEquals("embed-small-v1", e.modelId());
        assertSame(v, e.vector());
        assertRejected(() -> new Embedding("ch1", "", v));
        assertRejected(() -> new Embedding(null, "m", v));
        assertRejected(() -> new Embedding("ch1", "m", null));
    }

    @Test
    public void searchResultNeedsAChunkAndAFiniteScore() {
        Chunk chunk = new Chunk("ch1", "doc1", 0, "t", 0, 1);
        assertEquals(0.5, new SearchResult(chunk, 0.5).score(), 0.0);
        assertRejected(() -> new SearchResult(null, 0.5));
        assertRejected(() -> new SearchResult(chunk, Double.NaN));
        assertRejected(() -> new SearchResult(chunk, Double.POSITIVE_INFINITY));
    }

    @Test
    public void embeddingsOfRealVectorsCanBeRanked() {
        DenseVector query = DenseVector.of(1, 0, 0, 0, 0, 0, 0, 0, 0, 0);
        Embedding close = new Embedding("a", "m", DenseVector.of(0.9f, 0.1f, 0, 0, 0, 0, 0, 0, 0, 0));
        Embedding far = new Embedding("b", "m", DenseVector.of(0, 1, 0, 0, 0, 0, 0, 0, 0, 0));
        assertEquals(true, query.cosineSimilarity(close.vector()) > query.cosineSimilarity(far.vector()));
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
