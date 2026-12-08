package org.humancontinuum.humano.chat;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import org.junit.Test;

public class ConversationTest {

    @Test
    public void startsEmptyAndWithReturnsANewConversation() {
        Conversation c0 = Conversation.start("c1");
        Conversation c1 = c0.with(Message.of(Role.USER, "hello"));
        assertTrue(c0.messages().isEmpty());
        assertEquals(1, c1.messages().size());
        assertEquals("c1", c1.id());
        assertEquals(Role.USER, c1.messages().get(0).role());
    }

    @Test
    public void messagesKeepTheirOrder() {
        Conversation c = Conversation.start("c1")
                .with(Message.of(Role.SYSTEM, "s"))
                .with(Message.of(Role.USER, "u"))
                .with(Message.of(Role.ASSISTANT, "a"));
        assertEquals(List.of(Role.SYSTEM, Role.USER, Role.ASSISTANT),
                c.messages().stream().map(Message::role).toList());
    }

    @Test
    public void copiesTheInputListAndExposesAnUnmodifiableOne() {
        List<Message> source = new ArrayList<>();
        source.add(Message.of(Role.USER, "u"));
        Conversation c = new Conversation("c1", source);
        source.add(Message.of(Role.USER, "later"));
        assertEquals(1, c.messages().size());
        try {
            c.messages().add(Message.of(Role.USER, "x"));
            fail("expected UnsupportedOperationException");
        } catch (UnsupportedOperationException expected) {
            // ok
        }
    }

    @Test
    public void rejectsBadInput() {
        assertRejected(() -> Conversation.start(null));
        assertRejected(() -> Conversation.start(" "));
        assertRejected(() -> new Conversation("c1", null));
        assertRejected(() -> Conversation.start("c1").with(null));
        assertRejected(() -> new Message(null, "x", Instant.now()));
        assertRejected(() -> new Message(Role.USER, null, Instant.now()));
        assertRejected(() -> new Message(Role.USER, "x", null));
    }

    @Test
    public void messageContentMayBeEmpty() {
        assertSame("", Message.of(Role.ASSISTANT, "").content());
    }

    static void assertRejected(Runnable action) {
        try {
            action.run();
            fail("expected IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // ok
        }
    }
}
