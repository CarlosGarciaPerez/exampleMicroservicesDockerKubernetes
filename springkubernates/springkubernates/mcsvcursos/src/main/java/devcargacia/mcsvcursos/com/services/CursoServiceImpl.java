package devcargacia.mcsvcursos.com.services;

import devcargacia.mcsvcursos.com.clients.IUsuarioClientRest;
import devcargacia.mcsvcursos.com.model.Usuario;
import devcargacia.mcsvcursos.com.model.entity.Curso;
import devcargacia.mcsvcursos.com.model.entity.CursoUsuario;
import devcargacia.mcsvcursos.com.repositories.ICursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class CursoServiceImpl implements ICursoService {

    @Autowired
    private ICursoRepository cursoRepository;

    @Autowired
    private IUsuarioClientRest usuarioClientRest;

    @Override
    @Transactional(readOnly = true)
    public List<Curso> listarCursos() {
        return (List<Curso>) cursoRepository.findAll();
    }

    @Override
    @Transactional (readOnly = true)
    public Optional<Curso> buscarCursoPorId(Long id) {
        return cursoRepository.findById(id);
    }

    @Override
    @Transactional (readOnly = true)
    public Optional<Curso> buscarPorIdConUsuarios(Long id) {
        Optional<Curso> cursoOptional = cursoRepository.findById(id);
        if (cursoOptional.isPresent()) {
            Curso curso = cursoOptional.get();
            if(!curso.getCursoUsuarios().isEmpty()){
                List<Long> ids = curso.getCursoUsuarios()
                        .stream()
                        .map(CursoUsuario::getUsuarioId)
                        .toList();

                List<Usuario> usuarios = usuarioClientRest.obtenerUsuariosPorCurso(ids);
                curso.setUsuarios(usuarios);
            }
        return Optional.of(curso);
        }
        return Optional.empty();
    }

    @Override
    @Transactional
    public Curso guardarCurso(Curso curso) {
        return cursoRepository.save(curso);
    }

    @Override
    @Transactional
    public void eliminarCurso(Long id) {
        cursoRepository.deleteById(id);
    }

    @Override
    @Transactional
    public void eliminarCursoUsuarioPorUsuarioId(Long usuarioId) {
        cursoRepository.eliminarCursoUsuarioPorUsuarioId(usuarioId);
    }

    @Override
    @Transactional
    public Optional<Usuario> asignarUsuarioACurso(Usuario usuario, Long cursoId) {
        Optional<Curso> cursoOptional = cursoRepository.findById(cursoId);

        if (cursoOptional.isPresent()) {
            Usuario usuarioMcsvExists   = usuarioClientRest.detalleUsuario(usuario.getId());
            Curso curso = cursoOptional.get();
            CursoUsuario cursoUsuario = new CursoUsuario();
            cursoUsuario.setUsuarioId(usuarioMcsvExists.getId());
            curso.addCursoUsuario(cursoUsuario);
            cursoRepository.save(curso);

            return Optional.of(usuarioMcsvExists);
        }
        return Optional.empty();
    }

    @Override
    @Transactional
    public Optional<Usuario> crearUsuario(Usuario usuario, Long cursoId) {

        Optional<Curso> cursoOptional = cursoRepository.findById(cursoId);

        if (cursoOptional.isPresent()) {
            Usuario usuarioMcsvNuevo  = usuarioClientRest.crearUsuario(usuario);
            Curso curso = cursoOptional.get();
            CursoUsuario cursoUsuario = new CursoUsuario();
            cursoUsuario.setUsuarioId(usuarioMcsvNuevo.getId());
            curso.addCursoUsuario(cursoUsuario);
            cursoRepository.save(curso);

         return Optional.of(usuarioMcsvNuevo);
        }
        return Optional.empty();
    }

    @Override
    @Transactional
    public Optional<Usuario> eliminarUsuarioDeCurso(Usuario usuario, Long cursoId) {
        Optional<Curso> cursoOptional = cursoRepository.findById(cursoId);

        if (cursoOptional.isPresent()) {
            Usuario usuarioMcsvExists   = usuarioClientRest.detalleUsuario(usuario.getId());
            Curso curso = cursoOptional.get();
            CursoUsuario cursoUsuario = new CursoUsuario();
            cursoUsuario.setUsuarioId(usuarioMcsvExists.getId());
            curso.removeCursoUsuario(cursoUsuario);
            cursoRepository.save(curso);

            return Optional.of(usuarioMcsvExists);
        }
        return Optional.empty();
    }


}
