package devcargacia.mcsvcursos.com.controllers;

import devcargacia.mcsvcursos.com.model.Usuario;
import devcargacia.mcsvcursos.com.model.entity.Curso;
import devcargacia.mcsvcursos.com.services.ICursoService;
import feign.FeignException;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
public class CursosController {

    private final Logger logger = LoggerFactory.getLogger(CursosController.class);
    @Autowired
    private ICursoService cursoService;

    @GetMapping
    public ResponseEntity<List<Curso>> listarCursos() {
        return ResponseEntity.ok(cursoService.listarCursos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarCursoPorId(@PathVariable Long id) {
       // Optional<Curso> cursoOptional = cursoService.buscarCursoPorId(id);
         Optional<Curso> cursoOptional = cursoService.buscarPorIdConUsuarios(id);
         if (cursoOptional.isPresent()) {
                return ResponseEntity.ok(cursoOptional.get());
            } else { return ResponseEntity.notFound().build(); }
    }

    @PostMapping ("/")
    public ResponseEntity<?> crearCurso(@Valid @RequestBody Curso curso, BindingResult validResult) {
        if (validResult.hasErrors()) {
            return validarErroresCampos(validResult);
        }

        Curso cursoGuardado = cursoService.guardarCurso(curso);
        return ResponseEntity.status(HttpStatus.CREATED).body(cursoGuardado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?>  editarCurso(@Valid @RequestBody Curso curso, BindingResult validResult,
                                          @PathVariable Long id) {
        if (validResult.hasErrors()) {
            return validarErroresCampos(validResult);
        }

        Optional<Curso> cursoOptional = cursoService.buscarCursoPorId(id);
        if (cursoOptional.isPresent()) {
            Curso cursoActualizado = cursoOptional.get();
            cursoActualizado.setNombre(curso.getNombre());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(cursoService.guardarCurso(cursoActualizado));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarCurso(@PathVariable Long id) {
        Optional<Curso> cursoOptional = cursoService.buscarCursoPorId(id);
        if (cursoOptional.isPresent()) {
            cursoService.eliminarCurso(cursoOptional.get().getId());
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

   @PutMapping("/asignar-usuario/{idCurso}")
   public ResponseEntity<?> asignarUsuarioACurso(@RequestBody Usuario usuario,
                                                  @PathVariable Long idCurso) {
        Optional<Usuario> usuarioOptional;
         try {
            usuarioOptional = cursoService.asignarUsuarioACurso(usuario, idCurso);
         } catch (FeignException e) {
              return ResponseEntity.status(HttpStatus.NOT_FOUND)
                      .body(Collections.singletonMap("El usuario con ID " + idCurso + " no existe.",
                              "el id o error en la comunicacion" + e.getMessage()));
         }
        if(usuarioOptional.isPresent()) {
            return ResponseEntity.status(HttpStatus.CREATED).body(usuarioOptional.get());
        }
        return ResponseEntity.notFound().build();
    }


    @PostMapping("/crear-usuario/{idCurso}")
    public ResponseEntity<?> crearUsuario(@RequestBody Usuario usuario,
                                                  @PathVariable Long idCurso) {
        Optional<Usuario> usuarioOptional;
        try {
            usuarioOptional = cursoService.crearUsuario(usuario, idCurso);
        } catch (FeignException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Collections.singletonMap("NO SE LOGRO CREAR EL usuario con ID " + idCurso ,
                           "O hubo error en la comunicacion" + e.getMessage()));
        }
        if(usuarioOptional.isPresent()) {
            return ResponseEntity.status(HttpStatus.CREATED).body(usuarioOptional.get());
        }
        return ResponseEntity.notFound().build();
    }


    @DeleteMapping("/eliminar-usuario/{idCurso}")
    public ResponseEntity<?> eliminarUsuarioDeCurso(@RequestBody Usuario usuario,
                                                  @PathVariable Long idCurso) {
        Optional<Usuario> usuarioOptional;
        try {
            usuarioOptional = cursoService.eliminarUsuarioDeCurso(usuario, idCurso);
        } catch (FeignException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Collections.singletonMap("El usuario con ID " + idCurso + " no existe.",
                            "el id o error en la comunicacion" + e.getMessage()));
        }
        if(usuarioOptional.isPresent()) {
            return ResponseEntity.status(HttpStatus.OK).body(usuarioOptional.get());
        }
        return ResponseEntity.notFound().build();
    }

/// ///
    @DeleteMapping("/eliminar-curso-usuario/{usuarioId}")
    public ResponseEntity<?> eliminarCursoUsuarioPorUsuarioId(@PathVariable Long usuarioId) {
        try {
            cursoService.eliminarCursoUsuarioPorUsuarioId(usuarioId);
            logger.info("ingresando al metodo eliminarCursoUsuarioPorUsuarioId del controller CursosController");
            return ResponseEntity.noContent().build();
            } catch (Exception e) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Collections.singletonMap("El usuario con ID " + usuarioId + " no existe.",
                                "el id o error en la comunicacion" + e.getMessage()));
            }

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
