package cl.esfocar.trivia_api.controller;

import cl.esfocar.trivia_api.model.PreguntaTrivia;
import cl.esfocar.trivia_api.model.ResultadoTrivia;
import cl.esfocar.trivia_api.service.TriviaService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class TriviaController {
    private final TriviaService service;
    private final String claveAdmin;

    public TriviaController(TriviaService service, @Value("${clave.admin}") String claveAdmin) {
        this.service = service;
        this.claveAdmin = claveAdmin;
    }

    @GetMapping("/trivias")
    public List<PreguntaTrivia> listarTrivias() {
        return service.obtenerTodas();
    }

    // Solo quien conoce la clave puede agregar preguntas
    @PostMapping("/trivias")
    public ResponseEntity<PreguntaTrivia> crear(
            @RequestHeader(value = "X-API-KEY", defaultValue = "") String clave,
            @RequestBody PreguntaTrivia p) {
        if (claveAdmin.isBlank() || !claveAdmin.equals(clave)) return ResponseEntity.status(401).build();
        if (p.getPregunta() == null || p.getCategoria() == null || p.getOpciones() == null
                || p.getIndiceCorrecto() < 0 || p.getIndiceCorrecto() >= p.getOpciones().size()) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.status(201).body(service.crear(p));
    }

    @PostMapping("/resultados")
    public ResponseEntity<Void> guardarResultado(@RequestBody ResultadoTrivia resultado) {
        if (resultado.getIdLocal() == null) return ResponseEntity.badRequest().build();
        service.guardarResultado(resultado);
        return ResponseEntity.ok().build();
    }
}
