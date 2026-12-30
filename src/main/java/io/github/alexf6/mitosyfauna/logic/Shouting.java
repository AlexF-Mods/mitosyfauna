package io.github.alexf6.mitosyfauna.logic;

/** Reconoce un grito escrito en el chat, en cualquier idioma: con signo de exclamación o todo en mayúsculas. */
public final class Shouting {

    private static final int MIN_LETTERS = 3;

    private Shouting() {
    }

    /** O(n) en el largo del mensaje. */
    public static boolean isShout(String message) {
        if (message.indexOf('!') >= 0) {
            return true;
        }
        long letters = message.codePoints().filter(Character::isLetter).count();
        return letters >= MIN_LETTERS && message.codePoints().filter(Character::isLetter).allMatch(Character::isUpperCase);
    }
}
