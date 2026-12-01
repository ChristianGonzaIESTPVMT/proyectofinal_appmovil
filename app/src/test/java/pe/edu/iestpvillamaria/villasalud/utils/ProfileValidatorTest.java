package pe.edu.iestpvillamaria.villasalud.utils;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class ProfileValidatorTest {
    @Test public void emptyNameIsOptional() {
        assertEquals("", ProfileValidator.normalize(null));
        assertEquals(ProfileValidator.Error.NONE, ProfileValidator.validate(null));
        assertEquals(ProfileValidator.Error.NONE, ProfileValidator.validate("    "));
    }

    @Test public void normalizesLeadingTrailingAndRepeatedSpaces() {
        assertEquals("Ana María", ProfileValidator.normalize("  Ana   María  "));
    }

    @Test public void normalizesUnicodeSpacesAndTabs() {
        assertEquals("Ana María", ProfileValidator.normalize("\u00a0Ana\t\u2003María\u00a0"));
    }

    @Test public void permitsThirtyCodePointsAfterNormalization() {
        assertEquals(ProfileValidator.Error.NONE, ProfileValidator.validate("  " + "a".repeat(30) + "  "));
    }

    @Test public void rejectsThirtyOneCodePoints() {
        assertEquals(ProfileValidator.Error.TOO_LONG, ProfileValidator.validate("a".repeat(31)));
    }

    @Test public void countsSupplementaryCharactersOnce() {
        assertEquals(ProfileValidator.Error.NONE, ProfileValidator.validate("\uD83C\uDF3F".repeat(30)));
        assertEquals(ProfileValidator.Error.TOO_LONG, ProfileValidator.validate("\uD83C\uDF3F".repeat(31)));
    }

    @Test public void preservesAccentsAndPunctuation() {
        assertEquals("María-José O’Neill", ProfileValidator.normalize("María-José O’Neill"));
        assertEquals(ProfileValidator.Error.NONE, ProfileValidator.validate("María-José O’Neill"));
    }

    @Test public void rejectsControlCharacters() {
        assertEquals(ProfileValidator.Error.INVALID_CHARACTERS, ProfileValidator.validate("Ana\u0000"));
    }

    @Test public void rejectsInvisibleFormatting() {
        assertEquals(ProfileValidator.Error.INVALID_CHARACTERS, ProfileValidator.validate("Ana\u200B"));
    }

    @Test public void rejectsUnpairedSurrogates() {
        assertEquals(ProfileValidator.Error.INVALID_CHARACTERS, ProfileValidator.validate("Ana\uD800"));
    }
}
