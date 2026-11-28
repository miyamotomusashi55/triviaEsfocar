package cl.esfocar.trivia_api.service;

import cl.esfocar.trivia_api.model.PreguntaTrivia;
import org.springframework.stereotype.Service;
import java.util.List;

@Service 
public class TriviaService {
    private final List<PreguntaTrivia> preguntas = List.of(
        new PreguntaTrivia(
            1L,
            "Doctrina Institucional",
            "¿Cuál es el lema oficial que guía el actuar de Carabineros de Chile?",
            List.of("Orden y Patria", "Por la Razón o la Fuerza", "Servicio y Honor", "Lealtad y Disciplina"),
            0
        ),
        new PreguntaTrivia(
            2L,
            "Ética y probidad",
            "Ante un procedimiento policial en la vía pública, ¿qué principio exige actuar con imparcialidad y apego a la ley?",
            List.of("Discrecionalidad absoluta", "Legalidad y probidad administrativa", "Autonomía operativa", "Reserva institucional"),
            1
        ),
        new PreguntaTrivia(
            3L,
            "Primeros Auxilios",
            "En una evaluación primaria de emergencia (ABC), ¿qué representa la letra 'A'?",
            List.of("Apoyo emocional", "Apertura y control de vía aérea", "Análisis de pulso radial", "Aplicación de vendaje"),
            1

        ),
        new PreguntaTrivia(
            4L,
            "Prevención Comunitaria",
            "¿Cuál es el objetivo principal del Plan Cuadrante de Seguridad Preventiva?",
            List.of("Aumentar las multas de tránsito", "Acercar la labor preventiva a las necesidades de cada sector", "Reemplazar los tribunales locales", "Centralizar trámites administrativos"),
            1
        ),
        new PreguntaTrivia(
            5L,
            "Formación ESFOCAR",
            "¿Qué valor institucional implica responder de manera transparente por las propias decisiones y actos?",
            List.of("Responsabilidad", "Antigüedad", "Jerarquía", "Formalidad"),
            0
        ),
        new PreguntaTrivia(
            6L,
            "Historia Institucional",
            "¿En qué fecha fue fundada la institución de Carabineros de Chile?",
            List.of("18 de septiembre de 1810", "27 de abril de 1927", "21 de mayo de 1879", "12 de febrero de 1818"),
            1
        ),
        new PreguntaTrivia(
            7L,
            "Derechos Humanos",
            "¿Cuáles son los tres principios fundamentales que regulan el uso de la fuerza en la función policial?",
            List.of("Legalidad, necesidad y proporcionalidad", "Rapidez, reserva y contundencia", "Oportunidad, discreción y mando", "Jerarquía, obediencia y rigor"),
            0
        ),
        new PreguntaTrivia(
            8L,
            "Procedimiento penal",
            "Según el Código Procesal Penal, ¿qué caracteriza principalmente a un delito flagrante?",
            List.of("Ocurrió hace más de una semana sin testigos", "Solo existe una denuncia anónima por teléfono", "Se está cometiendo actualmente o acaba de cometerse", "Requiere siempre una orden judicial previa para intervenir"),
            2
        ),
        new PreguntaTrivia(
            9L,
            "Seguridad Vial",
            "¿Qué obligación indica la luz amarilla fija de un semáforo para un conductor?",
            List.of("Acelerar para cruzar antes de que cambie a rojo", "Detenerse antes de la línea de detención, salvo que no sea seguro hacerlo", "Ceder el paso únicamente a vehículos de emergencia", "Continuar a la misma velocidad sin precaución"),
            1
        ),
        new PreguntaTrivia(
            10L,
            "Educación Cívica",
            "¿Cuál es la norma fundamental de mayor jerarquía dentro del ordenamiento jurídico chileno?",
            List.of("La Constitución Política de la República", "Los reglamentos internos municipales", "Las ordenanzas de tránsito", "Los decretos alcaldicios"),
            0
        )
    );

    public List<PreguntaTrivia> obtenerTodas(){
        return preguntas;
    } 
}