package miCacharrito.controlador;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import miCacharrito.modelo.ViajesModelo;
import miCacharrito.repositorio.ViajesRepositorio;

@RestController
@RequestMapping("/viajes/v/")
@CrossOrigin(origins = "http://localhost:4200/")
public class controladoraViajes {

    @Autowired
    private ViajesRepositorio repositorioViajes;

    @GetMapping("/listarTodo/")
    public List<ViajesModelo> mostrarTodos() {

        return repositorioViajes.findAll();
    }

    @GetMapping("/buscarId/")
    public Object buscarId(
            @RequestParam("idViaje") Long idViaje) {

        if (repositorioViajes.existsById(idViaje)) {

            return repositorioViajes.findById(idViaje).get();
        }

        return "Viaje no encontrado";
    }

    @PostMapping("/guardarViaje/")
    public ResponseEntity<ViajesModelo> guardar(
            @RequestBody ViajesModelo v) {

        repositorioViajes.save(v);

        return ResponseEntity.ok(v);
    }

    @DeleteMapping("/eliminarViaje/")
    public String eliminar(
            @RequestParam("idViaje") Long idViaje) {

        if (repositorioViajes.existsById(idViaje)) {

            repositorioViajes.deleteById(idViaje);

            return "Viaje eliminado";
        }

        return "Viaje no existe";
    }

    @GetMapping("/buscarFecha/")
    public Object buscarFecha(
            @RequestParam("fecha") LocalDate fecha) {

        List<ViajesModelo> v =
                repositorioViajes.findByFecha(fecha);

        if (v.isEmpty()) {

            return "No se encontraron viajes";
        }

        return v;
    }

    @GetMapping("/buscarPuestos/")
    public Object buscarPuestos(
            @RequestParam("puestosDisponibles")
            int puestosDisponibles) {

        List<ViajesModelo> v =
                repositorioViajes
                .findByPuestosDisponibles(
                        puestosDisponibles);

        if (v.isEmpty()) {

            return "No se encontraron viajes";
        }

        return v;//Panesz  
    }
    
    
    //listar viajes disponibles
    @GetMapping("/listarDisponibilidad/")
    public Object listarDisponibilidad(
            @RequestParam("idViaje") Long idViaje) {

        if (!repositorioViajes.existsById(idViaje)) {

            return "Viaje no encontrado";
        }

        ViajesModelo viaje =
                repositorioViajes.findById(idViaje).get();

        // Validar fecha del viaje
        if (viaje.getFecha().isBefore(LocalDate.now())) {

            return "El viaje no esta disponible porque la fecha ya paso";
        }

        // Validar puestos disponibles
        if (viaje.getPuestosDisponibles() <= 0) {

            return "El viaje no esta disponible porque esta lleno";
        }

        return "El viaje esta disponible";
    }
    
    //verificar puestos disponibles
    @GetMapping("/verificarPuestos/")
    public Object verificarPuestos(
            @RequestParam("idViaje") Long idViaje) {

        if (!repositorioViajes.existsById(idViaje)) {

            return "Viaje no encontrado";
        }

        ViajesModelo viaje =
                repositorioViajes.findById(idViaje).get();

        if (viaje.getPuestosDisponibles() > 0) {

            return "Hay " +
                    viaje.getPuestosDisponibles() +
                    " puestos disponibles";
        }

        return "No hay puestos disponibles";
    }
    
    
}