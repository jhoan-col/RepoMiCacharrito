package miCacharrito.controlador;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import miCacharrito.modelo.DestinoModelo;
import miCacharrito.repositorio.DestinoRepositorio;

@RestController
@RequestMapping("/destino/d/")
@CrossOrigin(origins = "http://localhost:4200/")
public class controladoraDestino {

    @Autowired
    private DestinoRepositorio repositorioDestino;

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
        d.setIdDestino(null);
        DestinoModelo destinoGuardado = repositorioDestino.save(d);
        return ResponseEntity.ok(destinoGuardado);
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
    public String eliminar(@RequestParam("idDestino") Integer idDestino) {
        if (repositorioDestino.existsById(idDestino)) {
            repositorioDestino.deleteById(idDestino);
            return "Destino eliminado";
        }
        return "Destino no existe";
    }
}