package mx.taller.cuentas.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import mx.taller.cuentas.service.NumeroCuentaService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class InicioRunner implements CommandLineRunner{
    
    private final NumeroCuentaService numeroCuentaService;

    
    public InicioRunner (NumeroCuentaService numeroCuentaService) {
        this.numeroCuentaService = numeroCuentaService;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Aplicacion iniciada correctamente");
        log.debug("DEBUG");
        log.debug("Siguiente numero " + numeroCuentaService.siguiente());
    }




}
