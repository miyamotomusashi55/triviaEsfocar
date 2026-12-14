package cl.esfocar.trivia_api.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Documento {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long usuarioId;
    private String nombre;
    private String asignatura;
    private String tipoMime;
    private long tamanoBytes;
    private long fechaCarga;
    // El archivo completo (en PostgreSQL queda como bytea)
    @JsonIgnore
    @Column(length = 10485760)
    private byte[] contenido;
}
