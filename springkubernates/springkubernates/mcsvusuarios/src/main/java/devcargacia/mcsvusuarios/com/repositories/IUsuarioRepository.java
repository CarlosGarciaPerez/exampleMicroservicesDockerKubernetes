package devcargacia.mcsvusuarios.com.repositories;

import devcargacia.mcsvusuarios.com.entity.Usuario;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IUsuarioRepository extends CrudRepository<Usuario, Long> {

    Optional<Usuario> findByEmail (String email);

    @Query("SELECT u FROM Usuario u WHERE u.email = ?1")
    Optional<Usuario> buscarporEmail(String email);

    boolean existsByEmail(String email);
}
