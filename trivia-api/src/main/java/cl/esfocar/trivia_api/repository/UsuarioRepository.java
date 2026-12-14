package cl.esfocar.trivia_api.repository;

import cl.esfocar.trivia_api.model.*;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByCodigo(String codigo);
    Optional<Usuario> findByToken(String token);
}
