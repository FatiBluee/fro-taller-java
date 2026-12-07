package mx.taller.cuentas.model;

import java.math.BigDecimal;

import lombok.Getter;
import mx.taller.cuentas.enums.EstatusCuenta;
import mx.taller.cuentas.exception.CuentaBloqueadaException;
import mx.taller.cuentas.exception.DatoInvalidoException;
import mx.taller.cuentas.exception.MontoInvalidoException;
import mx.taller.cuentas.exception.SaldoInsuficienteException;
import mx.taller.cuentas.util.MontoUtil;

@Getter 
public class Cuenta {
    private Long id;
    private String numero;
    private String nombre;
    private BigDecimal saldo;
    private EstatusCuenta estatus;

    public Cuenta(String numero, String nombre, BigDecimal saldo) {

        // Ciclo 2: validar nombre
        if (nombre == null || nombre.isBlank()) {
            throw new DatoInvalidoException(
                "El nombre es obligatorio"
            );
        }
        //Ciclo 3
        if ( saldo.compareTo(BigDecimal.ZERO)<0 ) {
            throw new MontoInvalidoException(
                "No puedes tener saldo negativo"
            );
        }
        this.numero = numero;
        this.nombre = nombre;
        this.saldo = saldo;
        this.estatus = EstatusCuenta.ACTIVA;
    }

    public void bloquear() {
        this.estatus = EstatusCuenta.BLOQUEADA;
    }

    public void desbloquear() {
        this.estatus = EstatusCuenta.ACTIVA;
    }
    
    private void validarCuentaActiva() {
        if (this.estatus == EstatusCuenta.BLOQUEADA) {
            throw new CuentaBloqueadaException("La cuenta esta bloqueada");
        }
    }

    public void abonar(BigDecimal monto) {
    MontoUtil.validarPositivo(monto);
    validarCuentaActiva();
    saldo = saldo.add(monto);
    }

    public void cargar(BigDecimal monto) {
        MontoUtil.validarPositivo(monto);
        validarCuentaActiva();
        saldo = saldo.subtract(monto);
    }
}
