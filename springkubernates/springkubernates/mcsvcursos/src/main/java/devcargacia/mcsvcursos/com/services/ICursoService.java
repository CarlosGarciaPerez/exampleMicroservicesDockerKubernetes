package devcargacia.mcsvcursos.com.services;

import devcargacia.mcsvcursos.com.model.Usuario;
import devcargacia.mcsvcursos.com.model.entity.Curso;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public interface ICursoService {

    List<Curso> listarCursos();
    Optional<Curso> buscarCursoPorId(Long id);
    Optional<Curso> buscarPorIdConUsuarios(Long id);
    Curso guardarCurso(Curso curso);
    void eliminarCurso(Long id);

    void eliminarCursoUsuarioPorUsuarioId(Long usuarioId);

    Optional<Usuario>  asignarUsuarioACurso( Usuario usuario, Long cursoId);
    Optional<Usuario>  crearUsuario(Usuario usuario, Long cursoId);
    Optional<Usuario> eliminarUsuarioDeCurso(Usuario usuario, Long cursoId);
 }
