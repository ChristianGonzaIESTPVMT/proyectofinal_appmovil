package pe.edu.iestpvillamaria.villasalud.utils;

/** Reglas sin dependencias Android para poder verificarlas con JUnit. */
public final class ProfileValidator {
    public static final int MAX_NAME_LENGTH = 30;

    public enum Error { NONE, TOO_LONG, INVALID_CHARACTERS }

    private ProfileValidator() { }

    /** Recorta y agrupa espacios, incluidos los espacios Unicode pegados desde otro texto. */
    public static String normalize(String input) {
        if (input == null) return "";
        StringBuilder result = new StringBuilder();
        boolean pendingSpace = false;
        for (int offset = 0; offset < input.length();) {
            int character = input.codePointAt(offset);
            offset += Character.charCount(character);
            if (Character.isWhitespace(character) || Character.isSpaceChar(character)) {
                pendingSpace = result.length() > 0;
            } else {
                if (pendingSpace) result.append(' ');
                result.appendCodePoint(character);
                pendingSpace = false;
            }
        }
        return result.toString();
    }

    public static Error validate(String input) {
        String name = normalize(input);
        for (int offset = 0; offset < name.length();) {
            int character = name.codePointAt(offset);
            int type = Character.getType(character);
            if (Character.isISOControl(character) || type == Character.FORMAT
                    || type == Character.SURROGATE) {
                return Error.INVALID_CHARACTERS;
            }
            offset += Character.charCount(character);
        }
        // Se cuentan puntos de código, no unidades UTF-16: un símbolo no ocupa dos lugares.
        if (name.codePointCount(0, name.length()) > MAX_NAME_LENGTH) {
            return Error.TOO_LONG;
        }
        // El nombre vacío es válido: el perfil es opcional.
        return Error.NONE;
    }
}
