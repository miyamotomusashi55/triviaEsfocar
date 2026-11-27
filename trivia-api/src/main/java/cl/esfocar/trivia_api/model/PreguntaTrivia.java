package cl.esfocar.trivia_api.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PreguntaTrivia {
    private Long id;
    private String categoria;
    private String pregunta;
    private List<String> opciones;
    private int indiceCorrecto;
}