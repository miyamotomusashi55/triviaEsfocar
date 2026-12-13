package cl.esfocar.trivia_api.config;

import cl.esfocar.trivia_api.model.*;
import cl.esfocar.trivia_api.service.UsuarioService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

// Crea un usuario de prueba por cada tipo, si la tabla está vacía
@Component
public class UsuarioDataLoader implements CommandLineRunner {
    private final UsuarioService service;
    private final String clavePrueba;

    public UsuarioDataLoader(UsuarioService service, @Value("${clave.prueba}") String clavePrueba) {
        this.service = service;
        this.clavePrueba = clavePrueba;
    }

    @Override
    public void run(String... args) {
        if (clavePrueba.isBlank() || !service.listar().isEmpty()) return;
        for (TipoUsuario tipo : TipoUsuario.values()) {
            service.crear("Prueba " + tipo.name(), "PRUEBA-" + tipo.name(), clavePrueba, tipo);
        }
    }
}
