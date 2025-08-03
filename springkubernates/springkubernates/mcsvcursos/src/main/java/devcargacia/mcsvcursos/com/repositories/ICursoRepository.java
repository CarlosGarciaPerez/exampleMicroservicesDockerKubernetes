package devcargacia.mcsvcursos.com.repositories;

import devcargacia.mcsvcursos.com.model.entity.Curso;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface ICursoRepository extends CrudRepository<Curso, Long> {

    @Transactional
    @Modifying
    @Query("delete from CursoUsuario cu where cu.usuarioId= ?1")
    void eliminarCursoUsuarioPorUsuarioId(Long usuarioId);
}
