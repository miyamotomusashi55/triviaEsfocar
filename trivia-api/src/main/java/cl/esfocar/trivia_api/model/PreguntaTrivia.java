package cl.esfocar.trivia_api.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PreguntaTrivia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String categoria;
    private String pregunta;
    // @OrderColumn mantiene el orden, necesario para indiceCorrecto
    @ElementCollection(fetch = FetchType.EAGER)
    @OrderColumn
    private List<String> opciones;
    private int indiceCorrecto;
}