package mx.taller.cuentas.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

import mx.taller.cuentas.model.Cuenta;

@DataJpaTest
public class CuentaRepositoryTest{
    
    private final CuentaRepository cuentaRepository;
    private final TestEntityManager entityManager;

    @Autowired
    CuentaRepositoryTest(CuentaRepository cuentaRepository, TestEntityManager entityManager) {
        this.cuentaRepository = cuentaRepository;
        this.entityManager = entityManager;
    }

    @Test
    @DisplayName("1.Guardar cuenta nueva genera id no nulo")
    void guardarCuentaGeneraId(){
        Cuenta cuenta = new Cuenta("1000000", "Ana Lopez", new BigDecimal("100.00"));
        Cuenta guardada = cuentaRepository.save(cuenta);
        assertNotNull(guardada.getId());
    }

    @Test
    @DisplayName("2. Buscar por id tras flush y clear devuelve datos completos")
    void buscarPorIdTrasFlushYClear(){
        Cuenta guardada = cuentaRepository.save(
            new Cuenta("1000001", "Ana Lopez", new BigDecimal("200.00"))
        );

        Long id = guardada.getId();

        entityManager.flush();
        entityManager.clear();

        Optional<Cuenta> encontrada = cuentaRepository.findById(id);
        assertTrue(encontrada.isPresent());
        Cuenta cuentaBd = encontrada.get();
        assertEquals("1000001", cuentaBd.getNumero());
        assertEquals("Ana Lopez", cuentaBd.getNombre());
        assertEquals(0, cuentaBd.getSaldo().compareTo(new BigDecimal("200.00")));
        assertEquals(guardada.getEstatus(), cuentaBd.getEstatus());
    }

    @Test
    @DisplayName("3. Buscar por numero encuentra existente y devuelve vacío si no existe")
    void buscarPorNumero(){
        cuentaRepository.save(
            new Cuenta("1000001", "Ana Lopez", new BigDecimal("200.00"))
        );
        entityManager.flush();
        entityManager.clear();

        Optional<Cuenta> encontrada = cuentaRepository.findByNumero("1000001");
        assertTrue(encontrada.isPresent());
        assertEquals("Ana Lopez", encontrada.get().getNombre());

        Optional<Cuenta> noEncontrada = cuentaRepository.findByNumero("9999999");
        assertTrue(noEncontrada.isEmpty());
    }

    @Test
    @DisplayName("4. Eliminar por id tras flush y clear hace que findById devuelva vacío")
    void eliminarCuentaPorId() {
        Cuenta guardada = cuentaRepository.save(
                new Cuenta("1000001", "Ana Lopez", new BigDecimal("100.00"))
        );
        Long id = guardada.getId();

        entityManager.flush();
        entityManager.clear();

        cuentaRepository.deleteById(id);
        entityManager.flush();
        entityManager.clear();

        assertFalse(cuentaRepository.findById(id).isPresent());
    }

    
}
