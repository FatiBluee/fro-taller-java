package mx.taller.cuentas.exception;

/**
 * CuentaNoEncontradaException
 */
public class CuentaNoEncontradaException extends RecursoNoEncontradoException {
    public CuentaNoEncontradaException(Long id) {
        super("No existe la cuenta con id " + id);
    }
}