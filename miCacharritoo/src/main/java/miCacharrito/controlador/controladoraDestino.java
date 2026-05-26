package miCacharrito.controlador;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import miCacharrito.modelo.DestinoModelo;
import miCacharrito.modelo.ViajesModelo;
import miCacharrito.repositorio.DestinoRepositorio;
import miCacharrito.repositorio.ViajesRepositorio;

@RestController
@RequestMapping("/destino/d/")
@CrossOrigin(origins = "http://localhost:4200/")
public class controladoraDestino {

    @Autowired
    private DestinoRepositorio repositorioDestino;

    @Autowired
    private ViajesRepositorio repositorioViaje;

    @GetMapping("/listarTodo/")
    public List<DestinoModelo> listarTodo() {
        return repositorioDestino.findAll();
    }

    @GetMapping("/buscarId/")
    public Object buscarId(@RequestParam("idDestino") Integer idDestino) {
        if (repositorioDestino.existsById(idDestino)) {
            return repositorioDestino.findById(idDestino).get();
        }
        return "Destino no encontrado";
    }

    @GetMapping("/buscarNombre/")
    public Object buscarNombre(@RequestParam("nombreDestino") String nombreDestino) {
        List<DestinoModelo> destinos = repositorioDestino.findAll();
        for (DestinoModelo d : destinos) {
            if (d.getNombreDestino().equalsIgnoreCase(nombreDestino)) {
                return d;
            }
        }
        return "Destino no encontrado";
    }

    @GetMapping("/buscarTarifa/")
    public Object buscarTarifa(@RequestParam("idDestino") Integer idDestino) {
        if (repositorioDestino.existsById(idDestino)) {
            return repositorioDestino.findById(idDestino).get().getTarifaDestino();
        }
        return "Destino no encontrado";
    }

    @PostMapping("/guardarDestino/")
    public ResponseEntity<DestinoModelo> guardar(@RequestBody DestinoModelo d) {
        try {
            DestinoModelo nuevoDestino = new DestinoModelo();
            nuevoDestino.setIdDestino(null);
            nuevoDestino.setNombreDestino(d.getNombreDestino());
            nuevoDestino.setTarifaDestino(d.getTarifaDestino());
            DestinoModelo destinoGuardado = repositorioDestino.save(nuevoDestino);
            return ResponseEntity.ok(destinoGuardado);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body(null);
        }
    }

    @PutMapping("/actualizarDestino/")
    public Object actualizar(@RequestParam("idDestino") Integer idDestino, @RequestBody DestinoModelo d) {
        if (repositorioDestino.existsById(idDestino)) {
            d.setIdDestino(idDestino);
            repositorioDestino.save(d);
            return ResponseEntity.ok(d);
        }
        return "Destino no encontrado";
    }

    @DeleteMapping("/eliminarDestino/")
    public ResponseEntity<String> eliminar(@RequestParam("idDestino") Integer idDestino) {
        try {
            if (!repositorioDestino.existsById(idDestino)) {
                return ResponseEntity.status(404).body("Destino no existe");
            }
            
            List<ViajesModelo> viajes = repositorioViaje.findByIdDestino_IdDestino(idDestino);
            if (viajes != null && !viajes.isEmpty()) {
                return ResponseEntity.status(400).body("No se puede eliminar el destino porque tiene viajes asociados");
            }
            
            repositorioDestino.deleteById(idDestino);
            return ResponseEntity.ok("Destino eliminado correctamente");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error al eliminar el destino");
        }
    }
}