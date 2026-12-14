package cl.esfocar.trivia_api.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class ResultadoTrivia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true, nullable = false)
    private String idLocal;
    private String codigoEstudiante;
    private int puntaje;
    private int totalPreguntas;
    private long fecha;
}
