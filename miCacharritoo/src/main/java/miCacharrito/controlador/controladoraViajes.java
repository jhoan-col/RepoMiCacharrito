package miCacharrito.controlador;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import miCacharrito.modelo.AutomovilModelo;
import miCacharrito.modelo.DestinoModelo;
import miCacharrito.modelo.ViajesModelo;
import miCacharrito.modelo.ReservaModelo;
import miCacharrito.repositorio.AutomovilRepositorio;
import miCacharrito.repositorio.DestinoRepositorio;
import miCacharrito.repositorio.ViajesRepositorio;
import miCacharrito.repositorio.ReservaRepositorio;

@RestController
@RequestMapping("/viajes/v/")
@CrossOrigin(origins = "http://localhost:4200/")
public class controladoraViajes {

    @Autowired
    private ViajesRepositorio repositorioViajes;
    
    @Autowired
    private AutomovilRepositorio repositorioAutomovil;
    
    @Autowired
    private DestinoRepositorio repositorioDestino;
    
    @Autowired
    private ReservaRepositorio repositorioReserva;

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
    public ResponseEntity<?> guardar(@RequestBody Map<String, Object> datos) {
        try {
            System.out.println("=== GUARDANDO VIAJE ===");
            System.out.println("Datos recibidos: " + datos);
            
            Integer idAutomovil = ((Number) datos.get("idAutomovil")).intValue();
            Integer idDestino = ((Number) datos.get("idDestino")).intValue();
            String fecha = (String) datos.get("fecha");
            String horaSalida = (String) datos.get("horaSalida");
            Integer puestosDisponibles = ((Number) datos.get("puestosDisponibles")).intValue();
            
            if (idAutomovil == null) {
                return ResponseEntity.badRequest().body("El automóvil es requerido");
            }
            if (idDestino == null) {
                return ResponseEntity.badRequest().body("El destino es requerido");
            }
            if (fecha == null || fecha.isEmpty()) {
                return ResponseEntity.badRequest().body("La fecha es requerida");
            }
            if (horaSalida == null || horaSalida.isEmpty()) {
                return ResponseEntity.badRequest().body("La hora de salida es requerida");
            }
            if (puestosDisponibles == null || puestosDisponibles <= 0) {
                return ResponseEntity.badRequest().body("Los puestos disponibles deben ser mayores a 0");
            }
            
            AutomovilModelo automovil = repositorioAutomovil.findById(idAutomovil).orElse(null);
            DestinoModelo destino = repositorioDestino.findById(idDestino).orElse(null);
            
            if (automovil == null) {
                return ResponseEntity.badRequest().body("El automóvil no existe");
            }
            if (destino == null) {
                return ResponseEntity.badRequest().body("El destino no existe");
            }
            
            ViajesModelo nuevoViaje = new ViajesModelo();
            nuevoViaje.setIdAutomovil(automovil);
            nuevoViaje.setIdDestino(destino);
            nuevoViaje.setFecha(LocalDate.parse(fecha));
            nuevoViaje.setHoraSalida(horaSalida);
            nuevoViaje.setPuestosDisponibles(puestosDisponibles);
            
            ViajesModelo viajeGuardado = repositorioViajes.save(nuevoViaje);
            System.out.println("Viaje guardado: " + viajeGuardado);
            
            return ResponseEntity.ok(viajeGuardado);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error al guardar: " + e.getMessage());
        }
    }

    @PutMapping("/actualizarViaje/")
    public ResponseEntity<?> actualizar(@RequestParam("idViaje") Long idViaje, @RequestBody Map<String, Object> datos) {
        try {
            System.out.println("=== ACTUALIZANDO VIAJE ===");
            System.out.println("ID Viaje: " + idViaje);
            System.out.println("Datos recibidos: " + datos);
            
            if (!repositorioViajes.existsById(idViaje)) {
                return ResponseEntity.badRequest().body("Viaje no encontrado");
            }
            
            Integer idAutomovil = ((Number) datos.get("idAutomovil")).intValue();
            Integer idDestino = ((Number) datos.get("idDestino")).intValue();
            String fecha = (String) datos.get("fecha");
            String horaSalida = (String) datos.get("horaSalida");
            Integer puestosDisponibles = ((Number) datos.get("puestosDisponibles")).intValue();
            
            if (idAutomovil == null) {
                return ResponseEntity.badRequest().body("El automóvil es requerido");
            }
            if (idDestino == null) {
                return ResponseEntity.badRequest().body("El destino es requerido");
            }
            if (fecha == null || fecha.isEmpty()) {
                return ResponseEntity.badRequest().body("La fecha es requerida");
            }
            if (horaSalida == null || horaSalida.isEmpty()) {
                return ResponseEntity.badRequest().body("La hora de salida es requerida");
            }
            if (puestosDisponibles == null || puestosDisponibles <= 0) {
                return ResponseEntity.badRequest().body("Los puestos disponibles deben ser mayores a 0");
            }
            
            AutomovilModelo automovil = repositorioAutomovil.findById(idAutomovil).orElse(null);
            DestinoModelo destino = repositorioDestino.findById(idDestino).orElse(null);
            
            if (automovil == null) {
                return ResponseEntity.badRequest().body("El automóvil no existe");
            }
            if (destino == null) {
                return ResponseEntity.badRequest().body("El destino no existe");
            }
            
            ViajesModelo viajeExistente = repositorioViajes.findById(idViaje).get();
            viajeExistente.setIdAutomovil(automovil);
            viajeExistente.setIdDestino(destino);
            viajeExistente.setFecha(LocalDate.parse(fecha));
            viajeExistente.setHoraSalida(horaSalida);
            viajeExistente.setPuestosDisponibles(puestosDisponibles);
            
            ViajesModelo viajeActualizado = repositorioViajes.save(viajeExistente);
            System.out.println("Viaje actualizado: " + viajeActualizado);
            
            return ResponseEntity.ok(viajeActualizado);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error al actualizar: " + e.getMessage());
        }
    }

    @DeleteMapping("/eliminarViaje/")
    public ResponseEntity<?> eliminar(@RequestParam("idViaje") Long idViaje) {
        try {
            System.out.println("=== ELIMINANDO VIAJE ===");
            System.out.println("ID Viaje: " + idViaje);
            
            if (!repositorioViajes.existsById(idViaje)) {
                return ResponseEntity.badRequest().body("Viaje no existe");
            }
            
            List<ReservaModelo> reservas = repositorioReserva.findByIdViaje_IdViaje(idViaje);
            if (!reservas.isEmpty()) {
                return ResponseEntity.badRequest().body("No se puede eliminar el viaje porque tiene " + reservas.size() + " reservas asociadas");
            }
            
            repositorioViajes.deleteById(idViaje);
            return ResponseEntity.ok("Viaje eliminado correctamente");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error al eliminar: " + e.getMessage());
        }
    }
}