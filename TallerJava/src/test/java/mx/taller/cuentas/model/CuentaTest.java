package mx.taller.cuentas.model;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import mx.taller.cuentas.enums.EstatusCuenta;
import mx.taller.cuentas.exception.CuentaBloqueadaException;
import mx.taller.cuentas.exception.DatoInvalidoException;
import mx.taller.cuentas.exception.SaldoInsuficienteException;
import mx.taller.cuentas.exception.MontoInvalidoException;

public class CuentaTest {
    private Cuenta cuenta; 

    @BeforeEach 
    public void preparar(){
        cuenta = new Cuenta("1000000000", "Rocio Juarez", new BigDecimal("100.00"));
    }

    @Test 
    @DisplayName("Ciclo 1: guarda el numero y nace sin id")
    public void crearCreada(){
        assertEquals("1000000000", cuenta.getNumero());
        assertNull(cuenta.getId());
        assertEquals("Rocio Juarez", cuenta.getNombre());
        assertEquals(0, cuenta.getSaldo().compareTo(new BigDecimal("100.00")));
    }

    @Test
    @DisplayName("Ciclo 2: no permite crear una cuenta con titular vacío o nulo")
    void crearCuentaConTitularInvalido() {
        assertAll(
            () -> assertThrows(
                DatoInvalidoException.class,
                () -> new Cuenta(
                    "1000000000",
                    "  ",
                    new BigDecimal("100.00")
                )
            ),
            () -> assertThrows(
                DatoInvalidoException.class,
                () -> new Cuenta(
                    "1000000000",
                    null,
                    new BigDecimal("100.00")
                )
            )
        );
    }

    @Test 
    @DisplayName("Ciclo 3: No recibe saldos negativos")
    void saldoinicialNegativo() {
        assertThrows(MontoInvalidoException.class,()-> new Cuenta (
            "1805",
            "Ana Maria",
            new BigDecimal("-1"))
        );
    }

    @Test 
    @DisplayName("Ciclo 4: abonar saldo")
    void abonarSaldo(){
        cuenta.abonar(new BigDecimal("50.00"));
        assertEquals(new BigDecimal("150.00"), cuenta.getSaldo());
    }

    @Test 
    @DisplayName("Ciclo 5: Abonar saldo negativo o cero lanza exception")
    void validarMontoValidoEnAbonar(){
        assertAll(
            () -> assertThrows(
                MontoInvalidoException.class,
                () -> cuenta.abonar(new BigDecimal("0"))
            ),
            () -> assertThrows(
                MontoInvalidoException.class,
                () -> cuenta.abonar(new BigDecimal("-1"))
            )
        );
    }

    @Test 
    @DisplayName("Ciclo 6: Validar resta correcta con el metodo cargar")
    void validarCargar(){
        cuenta.cargar(new BigDecimal("30.00"));
        assertEquals(new BigDecimal("70.00"), cuenta.getSaldo());
    }

    @Test 
    @DisplayName("Ciclo 7: Carga cero o negativo lanza MontoInvalidoException")
    void cargaMontoIncorrecto(){
        assertAll(
            () -> assertThrows(
                MontoInvalidoException.class,
                () -> cuenta.cargar(new BigDecimal("0"))
            ),
            () -> assertThrows(
                MontoInvalidoException.class,
                () -> cuenta.cargar(new BigDecimal("-1"))
            ),
            () -> assertEquals(new BigDecimal("100.00"), cuenta.getSaldo()
            )
        );
    }

    @Test 
    @DisplayName("Ciclo 8: Saldo insuficiente")
    void cargarMasQueElSaldoInsuficiente () {
        assertThrows(SaldoInsuficienteException.class, 
            ()-> cuenta.cargar(new BigDecimal("100.01")));
        assertEquals(0, cuenta.getSaldo().compareTo(new BigDecimal("100.00")));
    }

    @Test
    @DisplayName("Ciclo 9: Toda cuenta nueva nace ACTIVA")
    void cuentaNuevaNaceActiva() {
        Cuenta nueva = new Cuenta("100000", "Ana Juarez", new BigDecimal("500.00"));
        assertEquals(EstatusCuenta.ACTIVA, nueva.getEstatus());
    }

    @Test
    @DisplayName("Ciclo 10: metodo bloquear deja la cuenta BLOQUEADA")
    void bloquearDejaCuentaBloqueada() {
        cuenta.bloquear();
        assertEquals(EstatusCuenta.BLOQUEADA, cuenta.getEstatus());
    }
    
    @Test
    @DisplayName("Ciclo 11: metodo desbloquear devuelve la cuenta a ACTIVA")
    void desbloquearDevuelveCuentaAActiva() {
        cuenta.bloquear();
        cuenta.desbloquear();
        assertEquals(EstatusCuenta.ACTIVA, cuenta.getEstatus());
    }

    @Test
    @DisplayName("Ciclo 12: Cuenta bloqueada rechaza abonos y no cambia el saldo")
    void cuentaBloqueadaNoAceptaAbonos() {
        BigDecimal saldoInicial = cuenta.getSaldo();
        cuenta.bloquear();

        assertThrows(
            CuentaBloqueadaException.class,
            () -> cuenta.abonar(new BigDecimal("100.00"))
        );
        assertEquals(saldoInicial, cuenta.getSaldo());
    }

    @Test
    @DisplayName("Ciclo 13: Cuenta bloqueada rechaza cargos y no cambia el saldo")
    void cuentaBloqueadaNoAceptaCargos() {
        BigDecimal saldoInicial = cuenta.getSaldo();
        cuenta.bloquear();

        assertThrows(
            CuentaBloqueadaException.class,
            () -> cuenta.cargar(new BigDecimal("50.00"))
        );
        assertEquals(saldoInicial, cuenta.getSaldo());
    }
    @Test
    @DisplayName("Ciclo 14: actualizarTitular cambia el titular")
    void actualizarTitularCambiaElTitular() {
        cuenta.actualizarTitular("Ana María López");

        assertEquals("Ana María López", cuenta.getNombre());
    }

    @Test
    @DisplayName("Ciclo 15 (R1): actualizarTitular rechaza un titular vacío o nulo y no lo cambia")
    void actualizarTitularVacioEsInvalido() {
        assertAll(
                () -> assertThrows(DatoInvalidoException.class, () -> cuenta.actualizarTitular("  ")),
                () -> assertThrows(DatoInvalidoException.class, () -> cuenta.actualizarTitular(null)));
        assertEquals("Rocio Juarez", cuenta.getNombre());
    }
}
