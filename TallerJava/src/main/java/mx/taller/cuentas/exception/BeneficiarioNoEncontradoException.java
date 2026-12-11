package mx.taller.cuentas.exception;

public class BeneficiarioNoEncontradoException extends RecursoNoEncontradoException {
    
    public BeneficiarioNoEncontradoException(Long id) {
        super("Beneficiario no encontrado con id: " + id);
    }
}