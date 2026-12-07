package mx.taller.cuentas.model;

import java.math.BigDecimal;

import lombok.Getter;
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
    }

    public void abonar(BigDecimal monto) {
    MontoUtil.validarPositivo(monto);
    saldo = saldo.add(monto);
    }

    public void cargar(BigDecimal monto) {
        MontoUtil.validarPositivo(monto);
        // validación de saldo suficiente y actualización de saldo
    }

    

}
