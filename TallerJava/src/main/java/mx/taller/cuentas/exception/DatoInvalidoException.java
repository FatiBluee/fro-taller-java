package mx.taller.cuentas.exception;

/**
 * DatoInvalidoException
 */
public class DatoInvalidoException extends RuntimeException{
    public DatoInvalidoException(String mensaje){
        super(mensaje);
    }
}
