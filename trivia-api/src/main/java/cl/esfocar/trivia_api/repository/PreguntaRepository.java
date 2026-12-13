package cl.esfocar.trivia_api.repository;

import cl.esfocar.trivia_api.model.PreguntaTrivia;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PreguntaRepository extends JpaRepository<PreguntaTrivia, Long> {}
