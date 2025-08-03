package devcargacia.mcsvcursos.com.clients;

import devcargacia.mcsvcursos.com.model.Usuario;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//@FeignClient(name="mcsvusuarios",  url="localhost:8001")
//@FeignClient(name="mcsvusuarios",  url="mcsvusuarios:8001")
//@FeignClient(name="mcsvusuarios",  url="${mcsv.usuarios.url}")
@FeignClient(name="mcsvusuarios")
public interface IUsuarioClientRest {

    @GetMapping("/{idUsuario}")
    public Usuario detalleUsuario(@PathVariable Long idUsuario);

    @PostMapping("/")
    public Usuario crearUsuario(@RequestBody Usuario usuario);

    @GetMapping("/usuariosPorCurso")
    List<Usuario> obtenerUsuariosPorCurso (@RequestParam Iterable<Long> ids);

}
