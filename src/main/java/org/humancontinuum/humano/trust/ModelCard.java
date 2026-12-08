package org.humancontinuum.humano.trust;

import java.util.List;

/**
 * What a user can know about a model before relying on it.
 *
 * @param id          a stable identifier, never blank
 * @param name        a human-readable name
 * @param version     the model version
 * @param source      where the weights came from, for example a URL
 * @param license     the license the weights are under
 * @param knownLimits plain-language limitations, such as languages or tasks it handles poorly
 */
public record ModelCard(String id, String name, String version, String source, String license,
                        List<String> knownLimits) {

    public ModelCard {
        if (id == null || id.isBlank() || name == null || name.isBlank() || version == null
                || version.isBlank() || source == null || source.isBlank() || license == null
                || license.isBlank() || knownLimits == null) {
            throw new IllegalArgumentException("id, name, version, source, license and knownLimits are required");
        }
        knownLimits = List.copyOf(knownLimits);
    }
}
