package org.example.tennisscoreboard.validator;

public class PlayerValidator {
    public static boolean isNameValid(String name) {
        return name != null && name.matches("^([a-zA-Zа-яА-ЯёЁ]{2,})(\\s[a-zA-Zа-яА-ЯёЁ]{2,}){0,2}$");
    }
}
