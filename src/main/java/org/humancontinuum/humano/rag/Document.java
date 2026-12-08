package org.humancontinuum.humano.rag;

import java.time.Instant;

/**
 * A source document the user added to their local knowledge base.
 *
 * @param id       a stable identifier, never blank
 * @param title    a human-readable title, never blank
 * @param source   where it came from, for example a file path or a URL, never blank
 * @param addedAt  when it was added
 */
public record Document(String id, String title, String source, Instant addedAt) {

    public Document {
        if (id == null || id.isBlank() || title == null || title.isBlank()
                || source == null || source.isBlank() || addedAt == null) {
            throw new IllegalArgumentException("id, title, source and addedAt are required");
        }
    }
}
