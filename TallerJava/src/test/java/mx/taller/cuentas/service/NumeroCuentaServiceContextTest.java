package mx.taller.cuentas.service;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import mx.taller.cuentas.service.impl.NumeroCuentaServiceImpl;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import mx.taller.cuentas.service.impl.NumeroCuentaServiceImpl;

@SpringBootTest 
public class NumeroCuentaServiceContextTest {

    private final NumeroCuentaService servicio;
    
    @Autowired
    NumeroCuentaServiceContextTest(NumeroCuentaService servicio) {
        this.servicio = servicio;
    }

    @Test
    void debeExistirBeanNumeroCuentaService() {
        assertNotNull(servicio);
        assertInstanceOf(NumeroCuentaServiceImpl.class, servicio);
    }

    @Test
    void numeroCuentaServiceDiezDigitosTest (){
        String numero = servicio.siguiente();
        assertTrue(numero.matches("\\d{10}"));
    }

}
