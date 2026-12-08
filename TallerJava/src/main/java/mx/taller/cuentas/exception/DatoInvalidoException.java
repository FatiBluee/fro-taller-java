package mx.taller.cuentas.exception;

/**
 * DatoInvalidoException
 */
public class DatoInvalidoException extends ReglaNegocioException{
    public DatoInvalidoException(String mensaje){
        super(mensaje);
    }
}
