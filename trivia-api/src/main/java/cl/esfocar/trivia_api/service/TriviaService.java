package cl.esfocar.trivia_api.service;

import cl.esfocar.trivia_api.model.PreguntaTrivia;
import cl.esfocar.trivia_api.model.ResultadoTrivia;
import cl.esfocar.trivia_api.repository.PreguntaRepository;
import cl.esfocar.trivia_api.repository.ResultadoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TriviaService {
    private final PreguntaRepository preguntas;
    private final ResultadoRepository resultados;

    public TriviaService(PreguntaRepository preguntas, ResultadoRepository resultados) {
        this.preguntas = preguntas;
        this.resultados = resultados;
    }

    public List<PreguntaTrivia> obtenerTodas() {
        return preguntas.findAll();
    }

    public PreguntaTrivia crear(PreguntaTrivia pregunta) {
        pregunta.setId(null);
        return preguntas.save(pregunta);
    }

    // Si la app reenvía el mismo resultado, no se duplica
    public void guardarResultado(ResultadoTrivia resultado) {
        if (resultados.existsByIdLocal(resultado.getIdLocal())) return;
        resultado.setId(null);
        resultados.save(resultado);
    }
}
