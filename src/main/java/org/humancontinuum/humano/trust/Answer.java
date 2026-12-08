package org.humancontinuum.humano.trust;

import java.util.List;

import org.humancontinuum.humano.rag.Citation;

/**
 * An assistant answer that says whether it is backed by the user's sources.
 * <p>
 * A grounded answer must carry at least one citation. When the sources do not support an answer,
 * use {@link #unknown(String)}.
 *
 * @param text      the answer text
 * @param citations the passages that support it
 * @param grounded  true if the answer is supported by the cited passages
 * @param modelId   the id of the {@link ModelCard} for the model that wrote it
 */
public record Answer(String text, List<Citation> citations, boolean grounded, String modelId) {

    public static final String UNKNOWN_TEXT = "I don't know based on the available sources.";

    public Answer {
        if (text == null || modelId == null || modelId.isBlank() || citations == null) {
            throw new IllegalArgumentException("text, citations and modelId are required");
        }
        citations = List.copyOf(citations);
        if (grounded && citations.isEmpty()) {
            throw new IllegalArgumentException("a grounded answer needs at least one citation");
        }
    }

    public static Answer unknown(String modelId) {
        return new Answer(UNKNOWN_TEXT, List.of(), false, modelId);
    }
}
