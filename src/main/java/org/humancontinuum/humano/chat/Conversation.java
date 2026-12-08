package org.humancontinuum.humano.chat;

import java.util.ArrayList;
import java.util.List;

/**
 * An immutable, ordered list of messages. {@link #with(Message)} returns a new conversation.
 *
 * @param id       a stable identifier, never blank
 * @param messages the messages, oldest first
 */
public record Conversation(String id, List<Message> messages) {

    public Conversation {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("id must not be blank");
        }
        if (messages == null) {
            throw new IllegalArgumentException("messages must not be null");
        }
        messages = List.copyOf(messages);
    }

    public static Conversation start(String id) {
        return new Conversation(id, List.of());
    }

    public Conversation with(Message message) {
        if (message == null) {
            throw new IllegalArgumentException("message must not be null");
        }
        List<Message> next = new ArrayList<>(messages);
        next.add(message);
        return new Conversation(id, next);
    }
}
