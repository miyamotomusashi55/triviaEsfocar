package cl.esfocar.trivia_api.controller;

import cl.esfocar.trivia_api.model.*;
import cl.esfocar.trivia_api.service.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Value;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {
    public record Registro(String nombre, String codigo, String clave) {}
    public record Edicion(String nombre, String codigo) {}
    public record Login(String codigo, String clave) {}

    private final UsuarioService service;
    private final String claveAdmin;

    public UsuarioController(UsuarioService service, @Value("${clave.admin}") String claveAdmin) {
        this.service = service;
        this.claveAdmin = claveAdmin;
    }

    // Quien se registra solo siempre queda como ESTUDIANTE
    @PostMapping
    public Usuario registrar(@RequestBody Registro r) {
        return service.crear(r.nombre(), r.codigo(), r.clave(), TipoUsuario.ESTUDIANTE);
    }

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Login l) {
        return Map.of("token", service.iniciarSesion(l.codigo(), l.clave()));
    }

    @GetMapping("/yo")
    public Usuario yo(@RequestHeader("X-TOKEN") String token) {
        return service.porToken(token);
    }

    @PutMapping("/yo")
    public Usuario editar(@RequestHeader("X-TOKEN") String token, @RequestBody Edicion e) {
        return service.editar(token, e.nombre(), e.codigo());
    }

    @GetMapping
    public List<Usuario> listar(@RequestHeader("X-API-KEY") String clave) {
        revisar(clave);
        return service.listar();
    }

    @PutMapping("/{id}/tipo")
    public Usuario cambiarTipo(@PathVariable("id") Long id, @RequestParam("tipo") TipoUsuario tipo,
                               @RequestHeader("X-API-KEY") String clave) {
        revisar(clave);
        return service.cambiarTipo(id, tipo);
    }

    private void revisar(String clave) {
        if (claveAdmin.isBlank() || !claveAdmin.equals(clave)) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
        }
    }
}
