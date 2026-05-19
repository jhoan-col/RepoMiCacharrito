package miCacharrito.controlador;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import miCacharrito.modelo.UsuarioModelo;
import miCacharrito.repositorio.UsuarioRepositorio;

@RestController
@RequestMapping("/usuario/u/")
@CrossOrigin(origins = "http://localhost:4200/")
public class controladoraUsuario {

    @Autowired
    private UsuarioRepositorio repositorioUsuario;

    @GetMapping("/listarTodo/")
    public List<UsuarioModelo> mostrarTodos() {
        return repositorioUsuario.findAll();
    }

    @GetMapping("/buscarId/")
    public Object buscarId(@RequestParam("idUsuario") int idUsuario) {
        if (repositorioUsuario.existsById(idUsuario)) {
            return repositorioUsuario.findById(idUsuario).get();
        }
        return "Usuario no encontrado";
    }

    @GetMapping("/buscarCedula/")
    public Object buscarCedula(@RequestParam("cedula") String cedula) {
        UsuarioModelo u = repositorioUsuario.findByCedula(cedula);
        if (u != null) {
            return u;
        }
        return "Usuario no encontrado";
    }

    @PostMapping("/guardarUsuario/")
    public ResponseEntity<UsuarioModelo> guardar(@RequestBody UsuarioModelo u) {
        repositorioUsuario.save(u);
        return ResponseEntity.ok(u);
    }

    @PutMapping("/actualizarUsuario/")
    public Object actualizar(@RequestParam("idUsuario") int idUsuario,
                             @RequestBody UsuarioModelo u) {
        if (repositorioUsuario.existsById(idUsuario)) {
            u.setIdUsuario(idUsuario);
            repositorioUsuario.save(u);
            return ResponseEntity.ok(u);
        }
        return "Usuario no encontrado";
    }

    @DeleteMapping("/eliminarUsuario/")
    public String eliminar(@RequestParam("idUsuario") int idUsuario) {
        if (repositorioUsuario.existsById(idUsuario)) {
            repositorioUsuario.deleteById(idUsuario);
            return "Usuario eliminado";
        }
        return "Usuario no existe";
    }
}