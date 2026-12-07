package org.example;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.example.excepciones.NotaInvalidaException;

import static org.junit.jupiter.api.Assertions.*;

class EstudianteTest {
    Estudiante estudiante;

    @BeforeAll
    static void comienzo(){
        System.out.println("Comienzo de pruebas:");
    }

    @AfterAll
    static void fin(){
        System.out.println("Fin de las pruebas");
    }

    //Reinicia los datos del estudiante antes de cada test
    @BeforeEach
    void setUp() {
        estudiante = new Estudiante(12345678, "Juan Pérez", "juan@mail.com", 1.0);
    }

    @AfterEach
    void tearDown() {
    }

    @Tag("estudiante_nota")
    @Test
    void testValoresIniciales() {
        assertAll("Se prueba que los valores iniciales sean válidos",
                () -> assertEquals("Juan Pérez", estudiante.nombre),
                () -> assertEquals(1.0, estudiante.getNota())
        );
    }

    @Tag("estudiante_nota")
    @Test
    void testAsignarNotasValidas() {
        for (double i = 1.0; i <= 10.0; i += 1.0) {
            estudiante.setNota(i);
            assertEquals(i, estudiante.getNota());
        }
    }

    @Tag("estudiante_nota")
    @Test
    void testNotaFueraDeRango() {
        assertAll("Notas fuera del rango permitido",
                () -> assertThrows(NotaInvalidaException.class, () -> estudiante.setNota(0.0)),
                () -> assertThrows(NotaInvalidaException.class, () -> estudiante.setNota(-2.0)),
                () -> assertThrows(NotaInvalidaException.class, () -> estudiante.setNota(11.0))
        );
    }

}