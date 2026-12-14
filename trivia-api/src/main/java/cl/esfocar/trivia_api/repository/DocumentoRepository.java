package cl.esfocar.trivia_api.repository;

import cl.esfocar.trivia_api.model.*;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DocumentoRepository extends JpaRepository<Documento, Long> {
    List<DocumentoResumen> findByUsuarioId(Long usuarioId);
    Optional<Documento> findByIdAndUsuarioId(Long id, Long usuarioId);
}
