package cl.esfocar.trivia_api;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class TriviaApiApplicationTests {

	@Test
	void cargaLasDiezPreguntas(
			@org.springframework.beans.factory.annotation.Autowired cl.esfocar.trivia_api.repository.PreguntaRepository repo) {
		org.junit.jupiter.api.Assertions.assertEquals(10, repo.count());
	}

}
