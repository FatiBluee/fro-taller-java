package mx.taller.cuentas.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Entity
@Getter 
@Table(name="beneficiario")
public class Beneficiario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (name = "alias")
    private String alias; 

    @Column (name = "numero_cuenta_destino", length = 10)
    private String numeroCuentaDestino;

    @Column (name = "activo")
    private boolean activo;

    public void setId(long id) {
        this.id = id;
    }

    public Beneficiario(String alias, String numeroCuentaDestino, boolean activo) {
        this.alias = alias;
        this.numeroCuentaDestino = numeroCuentaDestino;
        this.activo = activo;
    }

    public void setAlias(String alias) {
        this.alias = alias;
    }

    public void setNumeroCuentaDestino(String numeroCuentaDestino) {
       this.numeroCuentaDestino = numeroCuentaDestino;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}
