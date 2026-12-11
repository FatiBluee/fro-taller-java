package mx.taller.cuentas.service.impl;

import mx.taller.cuentas.exception.BeneficiarioNoEncontradoException;
import mx.taller.cuentas.exception.DatoInvalidoException;
import mx.taller.cuentas.model.Beneficiario;
import mx.taller.cuentas.repository.BeneficiarioRepository;
import mx.taller.cuentas.service.BeneficiarioService;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class BeneficiarioServiceImpl implements BeneficiarioService {

    private final BeneficiarioRepository beneficiarioRepository;

    public BeneficiarioServiceImpl(BeneficiarioRepository beneficiarioRepository) {
        this.beneficiarioRepository = beneficiarioRepository;
    }

    @Override
    public Beneficiario crear(Beneficiario beneficiario) {
        if (beneficiario.getNumeroCuentaDestino() == null || beneficiario.getNumeroCuentaDestino().length() != 10) {
            throw new DatoInvalidoException("El número de cuenta destino debe tener exactamente 10 dígitos");
        }
        return beneficiarioRepository.save(beneficiario);
    }

    @Override
    public Beneficiario buscarPorId(Long id) {
        return beneficiarioRepository.findById(id)
                .orElseThrow(() -> new BeneficiarioNoEncontradoException(id));
    }

    @Override
    public List<Beneficiario> listar() {
        return beneficiarioRepository.findAll();
    }

    @Override
    public Object consultar(Long id) {
        return beneficiarioRepository.findById(id)
                .orElseThrow(() -> new BeneficiarioNoEncontradoException(id));
    }

    @Override
    public Beneficiario actualizar(Long id, Beneficiario beneficiario) {
        Beneficiario beneficiarioExistente = beneficiarioRepository.findById(id)
                .orElseThrow(() -> new BeneficiarioNoEncontradoException(id));

        if (beneficiario.getNumeroCuentaDestino() != null && beneficiario.getNumeroCuentaDestino().length() != 10) {
            throw new DatoInvalidoException("El número de cuenta destino debe tener exactamente 10 dígitos");
        }

        beneficiarioExistente.setAlias(beneficiario.getAlias());
        beneficiarioExistente.setNumeroCuentaDestino(beneficiario.getNumeroCuentaDestino());
        beneficiarioExistente.setActivo(beneficiario.isActivo());

        return beneficiarioRepository.save(beneficiarioExistente);
    }

    @Override
    public void cerrar(Long id) {
        Beneficiario beneficiarioExistente = beneficiarioRepository.findById(id)
                .orElseThrow(() -> new BeneficiarioNoEncontradoException(id));
        beneficiarioRepository.delete(beneficiarioExistente);
    }
}