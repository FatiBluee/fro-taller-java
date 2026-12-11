package mx.taller.cuentas.service;

import java.util.List;

import mx.taller.cuentas.model.Beneficiario;

public interface BeneficiarioService {

    Beneficiario crear(Beneficiario beneficiario);

    Beneficiario buscarPorId(Long id);

    List<Beneficiario> listar();

    Object consultar(Long id);

    Beneficiario actualizar(Long id, Beneficiario beneficiario);

    void cerrar(Long id);
}