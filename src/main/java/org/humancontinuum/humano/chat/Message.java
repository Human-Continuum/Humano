package org.humancontinuum.humano.chat;

import java.time.Instant;

/**
 * One message in a {@link Conversation}.
 *
 * @param role      who wrote it
 * @param content   the text, which may be empty
 * @param createdAt when it was created
 */
public record Message(Role role, String content, Instant createdAt) {

    public Message {
        if (role == null || content == null || createdAt == null) {
            throw new IllegalArgumentException("role, content and createdAt must not be null");
        }
    }

    public static Message of(Role role, String content) {
        return new Message(role, content, Instant.now());
    }
}
