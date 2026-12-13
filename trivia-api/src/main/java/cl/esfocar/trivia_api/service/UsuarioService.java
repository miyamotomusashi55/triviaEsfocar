package cl.esfocar.trivia_api.service;

import cl.esfocar.trivia_api.model.*;
import cl.esfocar.trivia_api.repository.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.UUID;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {
    private final UsuarioRepository repository;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public Usuario crear(String nombre, String codigo, String clave, TipoUsuario tipo) {
        if (nombre == null || codigo == null || clave == null
                || clave.length() < 8 || clave.getBytes(StandardCharsets.UTF_8).length > 72
                || !codigo.trim().toUpperCase().matches("[A-Z0-9-]{3,30}")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Datos inválidos");
        }
        String limpio = codigo.trim().toUpperCase();
        if (repository.findByCodigo(limpio).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ese código ya está registrado");
        }
        Usuario usuario = new Usuario();
        usuario.setNombre(nombre.trim());
        usuario.setCodigo(limpio);
        usuario.setClaveProtegida(encoder.encode(clave));
        usuario.setTipoUsuario(tipo);
        return repository.save(usuario);
    }

    // Devuelve un token que identifica al usuario en las siguientes peticiones
    public String iniciarSesion(String codigo, String clave) {
        Usuario usuario = codigo == null ? null
                : repository.findByCodigo(codigo.trim().toUpperCase()).orElse(null);
        if (usuario == null || clave == null || !encoder.matches(clave, usuario.getClaveProtegida())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
        }
        usuario.setToken(UUID.randomUUID().toString());
        repository.save(usuario);
        return usuario.getToken();
    }

    public Usuario porToken(String token) {
        return repository.findByToken(token)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED));
    }

    public Usuario editar(String token, String nombre, String codigo) {
        Usuario usuario = porToken(token);
        if (nombre == null || codigo == null || !codigo.trim().toUpperCase().matches("[A-Z0-9-]{3,30}")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Datos inválidos");
        }
        String limpio = codigo.trim().toUpperCase();
        repository.findByCodigo(limpio).ifPresent(otro -> {
            if (!otro.getId().equals(usuario.getId())) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Ese código ya pertenece a otro usuario");
            }
        });
        usuario.setNombre(nombre.trim());
        usuario.setCodigo(limpio);
        return repository.save(usuario);
    }

    public Usuario cambiarTipo(Long id, TipoUsuario tipo) {
        Usuario usuario = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        usuario.setTipoUsuario(tipo);
        return repository.save(usuario);
    }

    public List<Usuario> listar() {
        return repository.findAll();
    }
}
