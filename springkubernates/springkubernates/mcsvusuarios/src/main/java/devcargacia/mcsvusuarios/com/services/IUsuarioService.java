package devcargacia.mcsvusuarios.com.services;

import devcargacia.mcsvusuarios.com.entity.Usuario;

import java.util.List;
import java.util.Optional;

public interface IUsuarioService {

    List<Usuario> listarUsuarios();
    Optional<Usuario> obtenerUsuarioPorId(Long id);
    Usuario guardarUsuario(Usuario usuario);
    void eliminarUsuario(Long id);
    List<Usuario> listarPorIds(Iterable<Long> ids );
    Optional<Usuario> buscarPorEmail (String email);
    boolean existePorEmail(String email);
}
