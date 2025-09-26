package org.example.tennisscoreboard.validator;

public class PlayerValidator {
    public static boolean isNameValid(String name) {
        return name != null && name.trim().matches("^([a-zA-Zа-яА-ЯёЁ\\s-]{2,120})$");
    }
}
