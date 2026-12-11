package mx.taller.cuentas.service.impl;

import mx.taller.cuentas.exception.BeneficiarioNoEncontradoException;
import mx.taller.cuentas.exception.DatoInvalidoException;
import mx.taller.cuentas.model.Beneficiario;
import mx.taller.cuentas.repository.BeneficiarioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BeneficiarioServiceImplTest {

    @Mock
    private BeneficiarioRepository beneficiarioRepository;

    @InjectMocks
    private BeneficiarioServiceImpl beneficiarioService;

    // 1. Crear correcto
    @Test
    void crearCuentaCorrecta() {
        Beneficiario nuevo = new Beneficiario();
        nuevo.setAlias("Mamá");
        nuevo.setNumeroCuentaDestino("1234567890"); // 10 dígitos
        nuevo.setActivo(true);

        when(beneficiarioRepository.save(any(Beneficiario.class))).thenAnswer(invocation -> {
            Beneficiario b = invocation.getArgument(0);
            b.setId(1L);
            return b;
        });

        Beneficiario resultado = beneficiarioService.crear(nuevo);

        assertNotNull(resultado.getId());
        assertEquals("Mamá", resultado.getAlias());
        verify(beneficiarioRepository).save(nuevo);
    }

    // 2. Crear con cuenta destino que NO tiene 10 dígitos
    @Test
    void crearCuentaDestinoDiferenteA10Digitos() {
        Beneficiario invalido = new Beneficiario();
        invalido.setAlias("Mamá");
        invalido.setNumeroCuentaDestino("12345"); 

        assertThrows(DatoInvalidoException.class, () -> beneficiarioService.crear(invalido));
        verify(beneficiarioRepository, never()).save(any(Beneficiario.class));
    }

    // 3. Buscar por ID correcto
    @Test
    void buscarPorIdExistente() {
        Beneficiario b = new Beneficiario();
        b.setId(1L);
        b.setAlias("Mamá");

        when(beneficiarioRepository.findById(1L)).thenReturn(Optional.of(b));

        Beneficiario resultado = beneficiarioService.buscarPorId(1L);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("Mamá", resultado.getAlias());
    }

    // 4. Buscar por ID no encontrado
    @Test
    void buscarPorIdNoExistente() {
        when(beneficiarioRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(BeneficiarioNoEncontradoException.class, () -> beneficiarioService.buscarPorId(99L));
    }
}