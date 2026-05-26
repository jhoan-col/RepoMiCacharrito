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
    public List<ViajesModelo> listarTodo() {
        return repositorioViajes.findAll();
    }

    @GetMapping("/buscarId/")
    public Object buscarId(@RequestParam("idViaje") Long idViaje) {
        if (repositorioViajes.existsById(idViaje)) {
            return repositorioViajes.findById(idViaje).get();
        }
        return "Viaje no encontrado";
    }

    @GetMapping("/buscarFecha/")
    public Object buscarFecha(@RequestParam("fecha") LocalDate fecha) {
        List<ViajesModelo> v = repositorioViajes.findByFecha(fecha);
        if (v.isEmpty()) {
            return "No hay viajes en esa fecha";
        }
        return v;
    }

    @GetMapping("/buscarPuestos/")
    public Object buscarPuestos(@RequestParam("puestosDisponibles") int puestosDisponibles) {
        List<ViajesModelo> v = repositorioViajes.findByPuestosDisponibles(puestosDisponibles);
        if (v.isEmpty()) {
            return "No hay viajes con esa cantidad de puestos disponibles";
        }
        return v;
    }

    @PostMapping("/guardarViaje/")
    public ResponseEntity<ViajesModelo> guardar(@RequestBody ViajesModelo v) {
        v.setIdViaje(null);
        ViajesModelo viajeGuardado = repositorioViajes.save(v);
        return ResponseEntity.ok(viajeGuardado);
    }

    @PutMapping("/actualizarViaje/")
    public Object actualizar(@RequestParam("idViaje") Long idViaje, @RequestBody ViajesModelo v) {
        if (repositorioViajes.existsById(idViaje)) {
            v.setIdViaje(idViaje);
            repositorioViajes.save(v);
            return ResponseEntity.ok(v);
        }
        return "Viaje no encontrado";
    }

    @DeleteMapping("/eliminarViaje/")
    public String eliminar(@RequestParam("idViaje") Long idViaje) {
        if (repositorioViajes.existsById(idViaje)) {
            repositorioViajes.deleteById(idViaje);
            return "Viaje eliminado";
        }
        return "Viaje no existe";
    }
}