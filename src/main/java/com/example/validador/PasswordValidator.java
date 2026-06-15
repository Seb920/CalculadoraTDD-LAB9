package com.example.validador;

public class PasswordValidator {

    public boolean validar(String password) {
        // Validación 1: Longitud mínima 8 caracteres
        if (password.length() < 8) {
            return false;
        }

        // Validación 2: Al menos una mayúscula
        if (!password.matches(".*[A-Z].*")) {
            return false;
        }

        // Validación 3: Al menos un número
        if (!password.matches(".*\\d.*")) {
            return false;
        }

        // Todas las validaciones pasaron
        return true;
    }
}