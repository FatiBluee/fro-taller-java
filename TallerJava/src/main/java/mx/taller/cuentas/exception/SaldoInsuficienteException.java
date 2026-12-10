package mx.taller.cuentas.exception;

/**
 * SaldoInsuficienteException
 */
public class SaldoInsuficienteException extends ReglaNegocioException {
    public SaldoInsuficienteException(String mensaje)
 {
    super(mensaje);
 }
}
