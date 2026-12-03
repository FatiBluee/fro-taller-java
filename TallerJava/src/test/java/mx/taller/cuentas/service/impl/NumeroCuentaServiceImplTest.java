package mx.taller.cuentas.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NumeroCuentaServiceImplTest {

    private NumeroCuentaServiceImpl servicio;

    @BeforeEach
    void setUp() {
        servicio = new NumeroCuentaServiceImpl();
    }

    @Test
    void debeGenerarNumeroDeDiezDigitos() {
        String numero = servicio.siguiente();

        assertTrue(numero.matches("\\d{10}"));
    }

    @Test
    void debeGenerarNumerosDistintosYConsecutivos() {
        String primero = servicio.siguiente();
        String segundo = servicio.siguiente();

        assertNotEquals(primero, segundo);

        assertEquals(
            Long.parseLong(primero) + 1,
            Long.parseLong(segundo)
        );
    }
}