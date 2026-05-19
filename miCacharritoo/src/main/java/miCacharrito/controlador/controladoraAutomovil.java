package miCacharrito.controlador;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import miCacharrito.modelo.AutomovilModelo;
import miCacharrito.repositorio.AutomovilRepositorio;

@RestController
@RequestMapping("/automovil/a/")
@CrossOrigin(origins = "http://localhost:4200/")
public class controladoraAutomovil {

    @Autowired
    private AutomovilRepositorio repositorioAutomovil;

    @GetMapping("/listarTodo/")
    public List<AutomovilModelo> mostrarTodos() {
        return repositorioAutomovil.findAll();
    }

    @GetMapping("/buscarId/")
    public Object buscarId(@RequestParam("idAutomovil") int idAutomovil) {
        if (repositorioAutomovil.existsById(idAutomovil)) {
            return repositorioAutomovil.findById(idAutomovil).get();
        }
        return "Automóvil no encontrado";
    }

    @GetMapping("/buscarDestino/")
    public Object buscarDestino(@RequestParam("destino") String destino) {
        List<AutomovilModelo> lista =
            repositorioAutomovil.findByDestinoAndEstado(destino, "activo");
        if (lista.isEmpty()) {
            return "No hay automóviles disponibles para ese destino";
        }
        return lista;
    }

    @PostMapping("/guardarAutomovil/")
    public ResponseEntity<AutomovilModelo> guardar(@RequestBody AutomovilModelo a) {
        repositorioAutomovil.save(a);
        return ResponseEntity.ok(a);
    }

    @PutMapping("/actualizarAutomovil/")
    public Object actualizar(@RequestParam("idAutomovil") int idAutomovil,
                             @RequestBody AutomovilModelo a) {
        if (repositorioAutomovil.existsById(idAutomovil)) {
            a.setIdAutomovil(idAutomovil);
            repositorioAutomovil.save(a);
            return ResponseEntity.ok(a);
        }
        return "Automóvil no encontrado";
    }

    @DeleteMapping("/eliminarAutomovil/")
    public String eliminar(@RequestParam("idAutomovil") int idAutomovil) {
        if (repositorioAutomovil.existsById(idAutomovil)) {
            repositorioAutomovil.deleteById(idAutomovil);
            return "Automóvil eliminado";
        }
        return "Automóvil no existe";
    }
}