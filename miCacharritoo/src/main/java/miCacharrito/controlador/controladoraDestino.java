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
    public List<DestinoModelo> mostrarTodos() {

        return repositorioDestino.findAll();
    }

    @GetMapping("/buscarId/")
    public Object buscarId(
            @RequestParam("idDestino") String idDestino) {

        if (repositorioDestino.existsById(idDestino)) {

            return repositorioDestino.findById(idDestino).get();
        }

        return "Destino no encontrado";
    }

    @PostMapping("/guardarDestino/")
    public ResponseEntity<DestinoModelo> guardar(
            @RequestBody DestinoModelo d) {

        repositorioDestino.save(d);

        return ResponseEntity.ok(d);
    }

    @DeleteMapping("/eliminarDestino/")
    public String eliminar(
            @RequestParam("idDestino") String idDestino) {

        if (repositorioDestino.existsById(idDestino)) {

            repositorioDestino.deleteById(idDestino);

            return "Destino eliminado";
        }

        return "Destino no existe";
    }

    @GetMapping("/buscarNombre/")
    public Object buscarNombre(
            @RequestParam("nombreDestino")
            String nombreDestino) {

        List<DestinoModelo> d =
                repositorioDestino
                .findByNombreDestino(nombreDestino);

        if (d.isEmpty()) {

            return "No se encontraron destinos";
        }

        return d;
    }
    
    
    @GetMapping("/buscarTarifa/")
    public Object buscarTarifa(
            @RequestParam("tarifaDestino")
            double tarifaDestino) {

        List<DestinoModelo> d =
                repositorioDestino
                .findByTarifaDestino(
                        tarifaDestino);

        if (d.isEmpty()) {

            return "No se encontraron destinos";
        }

        return d;
    }
    
}