package cl.esfocar.trivia_api.controller;

import cl.esfocar.trivia_api.model.*;
import cl.esfocar.trivia_api.repository.*;
import cl.esfocar.trivia_api.service.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.bind.annotation.*;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.springframework.http.ContentDisposition;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/documentos")
public class DocumentoController {
    private final DocumentoRepository repository;
    private final UsuarioService usuarios;

    public DocumentoController(DocumentoRepository repository, UsuarioService usuarios) {
        this.repository = repository;
        this.usuarios = usuarios;
    }

    @PostMapping
    public Documento subir(@RequestHeader("X-TOKEN") String token,
                           @RequestParam("archivo") MultipartFile archivo,
                           @RequestParam("asignatura") String asignatura) throws IOException {
        Documento d = new Documento();
        d.setUsuarioId(usuarios.porToken(token).getId());
        d.setNombre(archivo.getOriginalFilename());
        d.setAsignatura(asignatura);
        d.setTipoMime(archivo.getContentType());
        d.setTamanoBytes(archivo.getSize());
        d.setFechaCarga(System.currentTimeMillis());
        d.setContenido(archivo.getBytes());
        return repository.save(d);
    }

    @GetMapping
    public List<DocumentoResumen> listar(@RequestHeader("X-TOKEN") String token) {
        return repository.findByUsuarioId(usuarios.porToken(token).getId());
    }

    // Cada usuario solo puede descargar sus propios documentos
    @GetMapping("/{id}")
    public ResponseEntity<byte[]> descargar(@RequestHeader("X-TOKEN") String token,
                                            @PathVariable("id") Long id) {
        Documento d = repository.findByIdAndUsuarioId(id, usuarios.porToken(token).getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        ContentDisposition adjunto = ContentDisposition.attachment()
                .filename(d.getNombre(), StandardCharsets.UTF_8).build();
        return ResponseEntity.ok()
                .header("Content-Disposition", adjunto.toString())
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(d.getContenido());
    }
}
