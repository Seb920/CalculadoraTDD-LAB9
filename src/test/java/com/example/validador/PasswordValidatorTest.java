package com.example.validador;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PasswordValidatorTest {

    @Test
    public void testContrasenaInvalida() {
        PasswordValidator validator = new PasswordValidator();
        assertFalse(validator.validar("123")); // Contraseña muy corta (3 caracteres)
    }

    @Test
    public void testContrasenaValida() {
        PasswordValidator validator = new PasswordValidator();
        assertTrue(validator.validar("ClaveSegura123")); // Contraseña válida
    }
}