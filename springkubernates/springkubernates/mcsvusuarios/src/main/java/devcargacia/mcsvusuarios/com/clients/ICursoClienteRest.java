package devcargacia.mcsvusuarios.com.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;

//@FeignClient(name="mcsvcursos", url="host.docker.internal:8002")
//@FeignClient(name="mcsvcursos", url="localhost:8002")
//@FeignClient(name="mcsvcursos", url="mcsvcursos:8002")
//@FeignClient(name="mcsvcursos", url="${mcsv.cursos.url}")
@FeignClient(name="mcsvcursos")
public interface ICursoClienteRest {

    @DeleteMapping("/eliminar-curso-usuario/{usuarioId}")
    void  eliminarCursoUsuarioPorUsuarioId(@PathVariable Long usuarioId);

}
