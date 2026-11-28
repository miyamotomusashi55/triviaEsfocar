package cl.esfocar.trivia_api.controller;

import cl.esfocar.trivia_api.model.PreguntaTrivia;
import cl.esfocar.trivia_api.service.TriviaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.CrossOrigin;
import java.util.List;


@RestController
@RequestMapping("/api/trivias")
@CrossOrigin(origins = "*")
public class TriviaController {
    @Autowired 
    private TriviaService triviaService;

    @GetMapping
    public List<PreguntaTrivia> listarTrivias(){
        return triviaService.obtenerTodas();
    }
}