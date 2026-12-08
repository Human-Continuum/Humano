package org.humancontinuum.humano.rag;

import org.humancontinuum.tot.commons.math.DenseVector;

/**
 * The vector for one {@link Chunk}.
 * <p>
 * The model id is kept because vectors from different embedding models cannot be compared.
 *
 * @param chunkId the chunk this vector represents
 * @param modelId the embedding model that produced it
 * @param vector  the vector
 */
public record Embedding(String chunkId, String modelId, DenseVector vector) {

    public Embedding {
        if (chunkId == null || chunkId.isBlank() || modelId == null || modelId.isBlank() || vector == null) {
            throw new IllegalArgumentException("chunkId, modelId and vector are required");
        }
    }
}
