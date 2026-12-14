package cl.esfocar.trivia_api.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Usuario {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    @Column(unique = true, nullable = false)
    private String codigo;
    @Enumerated(EnumType.STRING)
    private TipoUsuario tipoUsuario;
    @JsonIgnore
    private String claveProtegida;
    @JsonIgnore
    private String token;
}
