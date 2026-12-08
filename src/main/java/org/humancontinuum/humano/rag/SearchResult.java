package org.humancontinuum.humano.rag;

/**
 * A chunk returned by a similarity search.
 *
 * @param chunk the matching chunk
 * @param score the similarity score, finite, higher is closer
 */
public record SearchResult(Chunk chunk, double score) {

    public SearchResult {
        if (chunk == null || !Double.isFinite(score)) {
            throw new IllegalArgumentException("chunk is required and score must be finite");
        }
    }
}
