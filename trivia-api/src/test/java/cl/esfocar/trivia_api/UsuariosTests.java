package cl.esfocar.trivia_api;

import cl.esfocar.trivia_api.service.UsuarioService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class UsuariosTests {
    @Autowired
    UsuarioService service;

    @Test
    void creaUnUsuarioPorTipoYPermiteIniciarSesion() {
        assertEquals(3, service.listar().size());
        String token = service.iniciarSesion("PRUEBA-ESTUDIANTE", "clave-de-prueba");
        assertEquals("PRUEBA-ESTUDIANTE", service.porToken(token).getCodigo());
    }
}
