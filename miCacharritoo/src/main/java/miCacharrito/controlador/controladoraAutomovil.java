package miCacharrito.controlador;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import miCacharrito.modelo.AutomovilModelo;
import miCacharrito.modelo.ViajesModelo;
import miCacharrito.repositorio.AutomovilRepositorio;
import miCacharrito.repositorio.ViajesRepositorio;

@RestController
@RequestMapping("/automovil/a/")
@CrossOrigin(origins = "http://localhost:4200/")
public class controladoraAutomovil {

    @Autowired
    private AutomovilRepositorio repositorioAutomovil;

    @Autowired
    private ViajesRepositorio repositorioViaje;

    @GetMapping("/listarTodo/")
    public List<AutomovilModelo> listarTodo() {
        return repositorioAutomovil.findAll();
    }

    @GetMapping("/buscarId/")
    public Object buscarId(@RequestParam("idAutomovil") Integer idAutomovil) {
        if (repositorioAutomovil.existsById(idAutomovil)) {
            return repositorioAutomovil.findById(idAutomovil).get();
        }
        return "Automovil no encontrado";
    }

    @GetMapping("/obtenerCapacidad/")
    public Object obtenerCapacidad(@RequestParam("idAutomovil") Integer idAutomovil) {
        if (repositorioAutomovil.existsById(idAutomovil)) {
            return repositorioAutomovil.findById(idAutomovil).get().getCapacidad();
        }
        return "Automovil no encontrado";
    }

    @PostMapping("/guardarAutomovil/")
    public ResponseEntity<AutomovilModelo> guardar(@RequestBody AutomovilModelo a) {
        repositorioAutomovil.save(a);
        return ResponseEntity.ok(a);
    }

    @PutMapping("/actualizarAutomovil/")
    public Object actualizar(@RequestParam("idAutomovil") Integer idAutomovil, @RequestBody AutomovilModelo a) {
        if (repositorioAutomovil.existsById(idAutomovil)) {
            a.setIdAutomovil(idAutomovil);
            repositorioAutomovil.save(a);
            return ResponseEntity.ok(a);
        }
        return "Automovil no encontrado";
    }

    @DeleteMapping("/eliminarAutomovil/")
    public ResponseEntity<String> eliminar(@RequestParam("idAutomovil") Integer idAutomovil) {
        try {
            if (!repositorioAutomovil.existsById(idAutomovil)) {
                return ResponseEntity.status(404).body("Automovil no existe");
            }
            
            List<ViajesModelo> viajes = repositorioViaje.findByIdAutomovil_IdAutomovil(idAutomovil);
            if (viajes != null && !viajes.isEmpty()) {
                return ResponseEntity.status(400).body("No se puede eliminar el automóvil porque tiene viajes programados");
            }
            
            repositorioAutomovil.deleteById(idAutomovil);
            return ResponseEntity.ok("Automovil eliminado correctamente");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error al eliminar el automóvil: " + e.getMessage());
        }
    }
}