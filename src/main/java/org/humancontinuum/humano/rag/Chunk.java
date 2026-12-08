package org.humancontinuum.humano.rag;

/**
 * A passage cut from a {@link Document}. This is the unit that gets embedded, retrieved and cited.
 *
 * @param id          a stable identifier, never blank
 * @param documentId  the id of the document it came from
 * @param index       its position within the document, starting at 0
 * @param text        the passage text
 * @param startOffset character offset in the document where the passage starts (inclusive)
 * @param endOffset   character offset where it ends (exclusive)
 */
public record Chunk(String id, String documentId, int index, String text, int startOffset, int endOffset) {

    public Chunk {
        if (id == null || id.isBlank() || documentId == null || documentId.isBlank() || text == null) {
            throw new IllegalArgumentException("id, documentId and text are required");
        }
        if (index < 0 || startOffset < 0 || endOffset < startOffset) {
            throw new IllegalArgumentException("invalid index or offsets");
        }
    }
}
