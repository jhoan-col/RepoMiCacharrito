package miCacharrito.controlador;

import java.util.Map;
import org.springframework.http.HttpStatus;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import miCacharrito.modelo.AdministradorModelo;
import miCacharrito.repositorio.AdministradorRepositorio;

@RestController
@RequestMapping("/administrador/a/")
@CrossOrigin(origins = "http://localhost:4200/")
public class controladoraAdministrador {

    @Autowired
    private AdministradorRepositorio repositorioAdministrador;

    @GetMapping("/listarTodo/")
    public List<AdministradorModelo> mostrarTodos() {
        return repositorioAdministrador.findAll();
    }

    @GetMapping("/buscarId/")
    public Object buscarId(@RequestParam("idAdministrador") int idAdministrador) {

        if (repositorioAdministrador.existsById(idAdministrador)) {
            return repositorioAdministrador.findById(idAdministrador).get();
        }

        return "Administrador no encontrado";
    }

    @PostMapping("/guardarAdministrador/")
    public ResponseEntity<AdministradorModelo> guardar(@RequestBody AdministradorModelo a) {

        repositorioAdministrador.save(a);
        return ResponseEntity.ok(a);
    }

    @DeleteMapping("/eliminarAdministrador/")
    public String eliminar(@RequestParam("idAdministrador") int idAdministrador) {

        if (repositorioAdministrador.existsById(idAdministrador)) {
            repositorioAdministrador.deleteById(idAdministrador);
            return "Administrador eliminado";
        }

        return "Administrador no existe";
    }

    @GetMapping("/buscarUsuario/")
    public Object buscarUsuario(@RequestParam("usuario") String usuario) {

        List<AdministradorModelo> a = repositorioAdministrador.findByUsuario(usuario);

        if (a.isEmpty()) {
            return "Administrador no encontrado";
        }

        return a;
    }

    // 🔐 LOGIN MEJORADO
    @PostMapping("/login/")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credenciales) {
        
        String usuario = credenciales.get("usuario");
        String contraseña = credenciales.get("contraseña");

        AdministradorModelo admin =
                repositorioAdministrador.findByUsuarioAndContraseña(usuario, contraseña);

        if (admin != null) {
            return ResponseEntity.ok(admin);
        }

        // Si falla, retornamos código HTTP 401 (Unauthorized) en lugar de un código 200 normal
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Usuario o contraseña incorrectos");
    }

    
    
}