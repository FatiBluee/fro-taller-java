package mx.taller.cuentas.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import mx.taller.cuentas.enums.EstatusCuenta;
import mx.taller.cuentas.exception.CuentaBloqueadaException;
import mx.taller.cuentas.exception.DatoInvalidoException;
import mx.taller.cuentas.exception.MontoInvalidoException;
import mx.taller.cuentas.exception.SaldoInsuficienteException;
import mx.taller.cuentas.util.MontoUtil;

@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Getter
@Table(name="cuenta")

public class Cuenta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "numero", unique = true)
    private String numero;

    @Column(name = "nombre", length = 100)
    private String nombre;

    @Column(name = "saldo", precision = 15, scale = 2)
    private BigDecimal saldo;

    @Column(name = "estatus")
    @Enumerated(EnumType.STRING)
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

    public void setId(Long id) {
        this.id = id;
    }

    private static void validarTitular(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new DatoInvalidoException("El nombre es obligatorio");
        }
    }

    public void actualizarTitular(String nombre) {
        validarTitular(nombre);
        this.nombre = nombre;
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
        if (saldo.compareTo(monto) < 0) {
            throw new SaldoInsuficienteException("Saldo insuficiente para cargar " + monto);
        }
        saldo = saldo.subtract(monto);
    }


}
