package org.humancontinuum.humano.rag;

/**
 * A pointer from an answer back to the passage that supports it.
 *
 * @param documentId  the source document
 * @param chunkId     the supporting chunk
 * @param startOffset character offset in the document where the cited text starts (inclusive)
 * @param endOffset   character offset where it ends (exclusive)
 */
public record Citation(String documentId, String chunkId, int startOffset, int endOffset) {

    public Citation {
        if (documentId == null || documentId.isBlank() || chunkId == null || chunkId.isBlank()) {
            throw new IllegalArgumentException("documentId and chunkId are required");
        }
        if (startOffset < 0 || endOffset < startOffset) {
            throw new IllegalArgumentException("invalid offsets");
        }
    }

    public static Citation of(Chunk chunk) {
        return new Citation(chunk.documentId(), chunk.id(), chunk.startOffset(), chunk.endOffset());
    }
}
