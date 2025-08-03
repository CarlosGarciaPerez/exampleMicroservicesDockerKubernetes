package devcargacia.mcsvusuarios.com.controllers;

import devcargacia.mcsvusuarios.com.entity.Usuario;
import devcargacia.mcsvusuarios.com.services.IUsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
public class UsuarioController {

    @Autowired
    private IUsuarioService usuarioService;

    @Autowired
    private ApplicationContext applicationContext;

    @Autowired
    private Environment environment;

    @GetMapping("/crash")
    public void crash(){
      ((ConfigurableApplicationContext) applicationContext).close();
    }

    @GetMapping
    public ResponseEntity<?>  listarUsuarios() {
        Map<String, Object> body=  new HashMap<>();
            body.put("Users", usuarioService.listarUsuarios());
            body.put("pod_info", environment.getProperty("MY_POD_NAME") + " : "
                               + environment.getProperty("MY_POD_IP") + " : ");
            body.put("texto", environment.getProperty("config.texto"));
     //   return Collections.singletonMap("Users", usuarioService.listarUsuarios());
            return ResponseEntity.ok(body);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> detalleUsuario(@PathVariable Long id) {
        Optional<Usuario> usuarioOptional = usuarioService.obtenerUsuarioPorId(id);

        if (usuarioOptional.isPresent()) {
            return ResponseEntity.ok(usuarioOptional.get());
        } else {
            return  ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> crearUsuario (@Valid @RequestBody Usuario usuario,
                                           BindingResult validResult) {

           // Validar si hay errores en los campos
        if (validResult.hasErrors()) {
            return validarErroresCampos(validResult);
        }
         // valida email vacio o si  ya existe
        if (!usuario.getEmail().isEmpty() &&
                usuarioService.existePorEmail(usuario.getEmail()))
        {      return ResponseEntity.badRequest()
                .body(Collections
                        .singletonMap("error", "El email ya está en uso!!!!!"));
        }


        Usuario nuevoUsuario = usuarioService.guardarUsuario(usuario);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoUsuario);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> editarUsuario(@Valid @RequestBody Usuario usuario,
                                           BindingResult validResult,
                                           @PathVariable Long id) {

        if (validResult.hasErrors()) {
            return validarErroresCampos(validResult);
        }

        Optional<Usuario> usuarioOptional = usuarioService.obtenerUsuarioPorId(id);
        if (usuarioOptional.isPresent()) {
            Usuario usuarioActualizado = usuarioOptional.get();

            // Validar si el email ya está en uso
            if ( !usuario.getEmail().isEmpty()
                    && !usuario.getEmail().equalsIgnoreCase(usuarioActualizado.getEmail())
                    && usuarioService.buscarPorEmail(usuario.getEmail()).isPresent())
            {
                return ResponseEntity.badRequest()
                        .body(Collections
                                .singletonMap("error", "El email ya está en uso"));
            }


            usuarioActualizado.setNombre(usuario.getNombre());
            usuarioActualizado.setEmail(usuario.getEmail());
            usuarioActualizado.setPassword(usuario.getPassword());

          //  Usuario usuarioActualizado = usuarioService.guardarUsuario(usuario);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(usuarioService.guardarUsuario(usuarioActualizado));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarUsuario(@PathVariable Long id) {
        Optional<Usuario> usuarioOptional = usuarioService.obtenerUsuarioPorId(id);

        if (usuarioOptional.isPresent()) {
            usuarioService.eliminarUsuario(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/usuariosPorCurso")
    public ResponseEntity<?> obtenerUsuariosPorCurso(@RequestParam List<Long> ids) {

        return ResponseEntity.ok(usuarioService.listarPorIds(ids));
    }

    @GetMapping("/authorized")
    public Map<String, Object> authorized ( @RequestParam (name ="code")  String code){
        return Collections.singletonMap("code", code);
    }

    private ResponseEntity<Map<String, String>> validarErroresCampos(BindingResult validResult) {
        Map<String, String> errores = new HashMap<>();
        validResult.getFieldErrors().forEach(error -> {
            errores.put( error.getField(), "El campo "+ error.getField() +
                    "  " + error.getDefaultMessage());
        });
        return ResponseEntity.badRequest().body(errores);
    }

}
