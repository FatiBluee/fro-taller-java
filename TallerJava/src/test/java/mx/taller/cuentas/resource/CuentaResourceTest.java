package mx.taller.cuentas.resource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.net.URI;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import jakarta.ws.rs.core.Response;
import mx.taller.cuentas.dto.CuentaRequestDto;
import mx.taller.cuentas.exception.CuentaNoEncontradaException;
import mx.taller.cuentas.model.Cuenta;
import mx.taller.cuentas.service.CuentaService;

@ExtendWith(MockitoExtension.class)
public class CuentaResourceTest {
    @Mock
    private CuentaService cuentaService;

    @InjectMocks
    private CuentaResource cuentaResource;

   @Test
    @DisplayName("consultar responde 200 con la cuenta que devuelve el servicio")
    void consultarResponde200CuentaExistente() {
        Cuenta cuenta = new Cuenta ("1000001", "Fatima Reynoso", new BigDecimal("500.00"));
        cuenta.setId(4L);
        when(cuentaService.consultar(4L)).thenReturn(cuenta);
        Response response = cuentaResource.consultar(4L);

        assertEquals(200, response.getStatus());
        assertSame(cuenta, response.getEntity());
    }

    @Test
    @DisplayName("consultar una cuenta inexistente deja pasar la excepción (el 404 lo pone el mapper)")
    void consultarInexistenteLanzaLaExcepcion() {
        //arrange
        when(cuentaService.consultar(1001L)).thenThrow(new CuentaNoEncontradaException(1001L));
        //act y assert 
        assertThrows(CuentaNoEncontradaException.class, () -> cuentaResource.consultar(1001L));
    }

    @Test
    @DisplayName("abrir una cuenta responde 201 y la locacion es /cuentas/{id}")
    void abrirResponde201ConLocation() {
        CuentaRequestDto dto = new CuentaRequestDto();
        dto.setNombre("Ana Lopez");
        dto.setSaldoInicial(new BigDecimal("100.00"));

        Cuenta cuenta = new Cuenta("1000001", "Ana Lopez",  new BigDecimal("100.00"));
        cuenta.setId(1l);
        when(cuentaService.abrir("Ana Lopez", new BigDecimal("100.00"))).thenReturn(cuenta);

        Response response = cuentaResource.abrir(dto);

        assertEquals(201, response.getStatus());
        assertEquals(URI.create("/cuentas/1"), response.getLocation()); //.getPath()
        verify(cuentaService).abrir("Ana Lopez", new BigDecimal("100.00"));
    }

    @Test
    @DisplayName("cerrar responde 204 sin cuerpo y llama al servicio")
    void cerrarResponde204() {

        doNothing().when(cuentaService).cerrar(3L);
        Response response = cuentaResource.cerrar(3L);

        assertEquals(204, response.getStatus());
        verify(cuentaService).cerrar(3L);
    }


    
}
