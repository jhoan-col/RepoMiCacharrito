package miCacharrito.controlador;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import miCacharrito.modelo.ReservaModelo;
import miCacharrito.repositorio.ReservaRepositorio;

@RestController
@RequestMapping("/reserva/r/")
@CrossOrigin(origins = "http://localhost:4200")
public class controladoraReserva {

    @Autowired
    private ReservaRepositorio repositorioReserva;

    @GetMapping("/listarTodo/")
    public List<ReservaModelo> listarTodo() {
        return repositorioReserva.findAll();
    }

    @GetMapping("/buscarId/")
    public Object buscarId(@RequestParam("idReserva") Long idReserva) {
        if (repositorioReserva.existsById(idReserva)) {
            return repositorioReserva.findById(idReserva).get();
        }
        return "Reserva no encontrada";
    }

    @GetMapping("/buscarPorEstado/")
    public Object buscarPorEstado(@RequestParam("estado") String estado) {
        List<ReservaModelo> r = repositorioReserva.findByEstado(estado);
        if (r.isEmpty()) {
            return "No se encontraron reservas con ese estado";
        }
        return r;
    }

    @GetMapping("/buscarPorFecha/")
    public Object buscarPorFecha(@RequestParam("fechaReserva") LocalDate fechaReserva) {
        List<ReservaModelo> r = repositorioReserva.findByFechaReserva(fechaReserva);
        if (r.isEmpty()) {
            return "No se encontraron reservas en esa fecha";
        }
        return r;
    }

    @PostMapping("/guardarReserva/")
    public ResponseEntity<ReservaModelo> guardar(@RequestBody ReservaModelo reserva) {
        reserva.setIdReserva(null);
        ReservaModelo nuevaReserva = repositorioReserva.save(reserva);
        return ResponseEntity.ok(nuevaReserva);
    }

    @PutMapping("/actualizarReserva/")
    public Object actualizar(@RequestParam("idReserva") Long idReserva, @RequestBody ReservaModelo reserva) {
        if (repositorioReserva.existsById(idReserva)) {
            reserva.setIdReserva(idReserva);
            repositorioReserva.save(reserva);
            return ResponseEntity.ok(reserva);
        }
        return "Reserva no encontrada";
    }

    @DeleteMapping("/eliminarReserva/")
    public String eliminar(@RequestParam("idReserva") Long idReserva) {
        if (repositorioReserva.existsById(idReserva)) {
            repositorioReserva.deleteById(idReserva);
            return "Reserva eliminada";
        }
        return "Reserva no existe";
    }

    @PutMapping("/cancelarReserva/")
    public Object cancelarReserva(@RequestParam("idReserva") Long idReserva) {
        if (repositorioReserva.existsById(idReserva)) {
            ReservaModelo reserva = repositorioReserva.findById(idReserva).get();
            reserva.setEstado("Cancelada");
            repositorioReserva.save(reserva);
            return "Reserva cancelada correctamente";
        }
        return "Reserva no encontrada";
    }

    @PutMapping("/registrarPago/")
    public Object registrarPago(@RequestParam("idReserva") Long idReserva) {
        if (repositorioReserva.existsById(idReserva)) {
            ReservaModelo reserva = repositorioReserva.findById(idReserva).get();
            reserva.setEstado("Pagada");
            repositorioReserva.save(reserva);
            return "Pago registrado correctamente";
        }
        return "Reserva no encontrada";
    }
}