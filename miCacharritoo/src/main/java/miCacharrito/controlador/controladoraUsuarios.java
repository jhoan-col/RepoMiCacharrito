package miCacharrito.controlador;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import miCacharrito.modelo.UsuarioModelo;
import miCacharrito.modelo.ViajesModelo;

import miCacharrito.repositorio.UsuarioRepositorio;
import miCacharrito.repositorio.ViajesRepositorio;

@RestController
@RequestMapping("/usuarios/u/")
@CrossOrigin(origins = "http://localhost:4200/")
public class controladoraUsuarios {

    @Autowired
    private UsuarioRepositorio repositorioUsuarios;

    @Autowired
    private ViajesRepositorio repositorioViajes;

    @GetMapping("/listarTodo/")
    public List<UsuarioModelo> mostrarTodos() {

        return repositorioUsuarios.findAll();
    }

    @GetMapping("/buscarId/")
    public Object buscarId(
            @RequestParam("idUsuario") String idUsuario) {

        if (repositorioUsuarios.existsById(idUsuario)) {

            return repositorioUsuarios.findById(idUsuario).get();
        }

        return "Usuario no encontrado";
    }

    @PostMapping("/guardarUsuario/")
    public ResponseEntity<UsuarioModelo> guardar(
            @RequestBody UsuarioModelo u) {

        repositorioUsuarios.save(u);

        return ResponseEntity.ok(u);
    }

    @DeleteMapping("/eliminarUsuario/")
    public String eliminar(
            @RequestParam("idUsuario") String idUsuario) {

        if (repositorioUsuarios.existsById(idUsuario)) {

            repositorioUsuarios.deleteById(idUsuario);

            return "Usuario eliminado";
        }

        return "Usuario no existe";
    }

    @GetMapping("/buscarNombre/")
    public Object buscarNombre(
            @RequestParam("nombre") String nombre) {

        List<UsuarioModelo> u =
                repositorioUsuarios.findByNombre(nombre);

        if (u.isEmpty()) {

            return "Usuario no encontrado";
        }

        return u;
    }

    @GetMapping("/buscarApellidos/")
    public Object buscarApellidos(
            @RequestParam("apellidos") String apellidos) {

        List<UsuarioModelo> u =
                repositorioUsuarios.findByApellidos(apellidos);

        if (u.isEmpty()) {

            return "Usuario no encontrado";
        }

        return u;
    }

    @GetMapping("/buscarCedula/")
    public Object buscarCedula(
            @RequestParam("cedula") String cedula) {

        List<UsuarioModelo> u =
                repositorioUsuarios.findByCedula(cedula);

        if (u.isEmpty()) {

            return "Usuario no encontrado";
        }

        return u;
    }

    // Buscar viajes
    @GetMapping("/buscarViaje/")
    public Object buscarViaje(
 
            @RequestParam("idDestino")
            Long idDestino,

            @RequestParam("fecha")
            LocalDate fecha) {

        List<ViajesModelo> viajes =
                repositorioViajes
                .findByIdDestino_IdDestinoAndFecha(
                        idDestino,
                        fecha);

        if (viajes.isEmpty()) {
            return "No se encontraron viajes";
        }

        return viajes;
    }
    
    //
}