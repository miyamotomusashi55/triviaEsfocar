package cl.esfocar.trivia_api.repository;

import cl.esfocar.trivia_api.model.ResultadoTrivia;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ResultadoRepository extends JpaRepository<ResultadoTrivia, Long> {
    boolean existsByIdLocal(String idLocal);
}
