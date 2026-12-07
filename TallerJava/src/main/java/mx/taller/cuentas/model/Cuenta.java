package mx.taller.cuentas.model;

import java.math.BigDecimal;

import lombok.Getter;
import mx.taller.cuentas.exception.DatoInvalidoException;
import mx.taller.cuentas.exception.MontoInvalidoException;
import mx.taller.cuentas.exception.SaldoInsuficienteException;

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

    public void cargar(BigDecimal monto) {
        if(saldo.compareTo(monto)<0){
            throw new SaldoInsuficienteException("Saldo insuficiente ");
        }
        if( monto.compareTo(BigDecimal.ZERO)<=0){
            throw new MontoInvalidoException("El monto no puede ser menor que 0");
        }
        saldo = saldo.subtract(monto);  
    }

    public void abonar(BigDecimal monto) {
        if(monto.compareTo(BigDecimal.ZERO)<=0){
            throw new MontoInvalidoException("El monto no puede ser menor que cero");
        }
        saldo = saldo.add(monto);
    }

}
