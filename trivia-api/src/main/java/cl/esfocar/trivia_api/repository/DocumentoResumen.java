package cl.esfocar.trivia_api.repository;


// Para listar sin traer el contenido de cada archivo
public interface DocumentoResumen {
    Long getId();
    String getNombre();
    String getAsignatura();
    String getTipoMime();
    long getTamanoBytes();
    long getFechaCarga();
}
