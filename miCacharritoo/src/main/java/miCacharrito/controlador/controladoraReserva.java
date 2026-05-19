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
@CrossOrigin(origins = "http://localhost:4200/")
public class controladoraReserva {

    @Autowired
    private ReservaRepositorio repositorioReserva;

    @GetMapping("/listarTodo/")
    public List<ReservaModelo> mostrarTodos() {

        return repositorioReserva.findAll();
    }

    @GetMapping("/buscarId/")
    public Object buscarId(
            @RequestParam("idReserva") Long idReserva) {

        if (repositorioReserva.existsById(idReserva)) {

            return repositorioReserva.findById(idReserva).get();
        }

        return "Reserva no encontrada";
    }

    @PostMapping("/guardarReserva/")
    public ResponseEntity<ReservaModelo> guardar(
            @RequestBody ReservaModelo r) {

        repositorioReserva.save(r);

        return ResponseEntity.ok(r);
    }

    @DeleteMapping("/eliminarReserva/")
    public String eliminar(
            @RequestParam("idReserva") Long idReserva) {

        if (repositorioReserva.existsById(idReserva)) {

            repositorioReserva.deleteById(idReserva);

            return "Reserva eliminada";
        }

        return "Reserva no existe";
    }

    @GetMapping("/buscarEstado/")
    public Object buscarEstado(
            @RequestParam("estado")
            String estado) {

        List<ReservaModelo> r =
                repositorioReserva
                .findByEstado(estado);

        if (r.isEmpty()) {

            return "No se encontraron reservas";
        }

        return r;
    }

    @GetMapping("/buscarFecha/")
    public Object buscarFecha(
            @RequestParam("fechaReserva")
            LocalDate fechaReserva) {

        List<ReservaModelo> r =
                repositorioReserva
                .findByFechaReserva(
                        fechaReserva);

        if (r.isEmpty()) {

            return "No se encontraron reservas";
        }

        return r;
    }

    
    @PutMapping("/asignarPuesto/")
    public Object asignarPuesto(

            @RequestParam("idReserva") Long idReserva,
            @RequestParam("numeroPuesto") int numeroPuesto) {

        if (repositorioReserva.existsById(idReserva)) {

            ReservaModelo r =
                    repositorioReserva
                    .findById(idReserva).get();

            r.setNumeroPuesto(numeroPuesto);

            repositorioReserva.save(r);

            return "Puesto asignado correctamente";
        }

        return "Reserva no encontrada";
    }
    
    
    @PutMapping("/confirmarReserva/")
    public Object confirmarReserva(
            
            @RequestParam("idReserva") Long idReserva) {

        if (repositorioReserva.existsById(idReserva)) {

            ReservaModelo r =
                    repositorioReserva
                    .findById(idReserva).get();

            r.setEstado("Confirmada");

            repositorioReserva.save(r);

            return "Reserva confirmada";
        }

        return "Reserva no encontrada";
    }
    
    
    @PutMapping("/cancelarReserva/")
    public Object cancelarReserva(

            @RequestParam("idReserva") Long idReserva) {

        if (repositorioReserva.existsById(idReserva)) {

            ReservaModelo r =
                    repositorioReserva
                    .findById(idReserva).get();

            r.setEstado("Cancelada");

            repositorioReserva.save(r);

            return "Reserva cancelada";
        }

        return "Reserva no encontrada";
    }
    
    
    @PutMapping("/registrarPago/")
    public Object registrarPago(

            @RequestParam("idReserva") Long idReserva) {

        if (repositorioReserva.existsById(idReserva)) {

            ReservaModelo r =
                    repositorioReserva
                    .findById(idReserva).get();

            r.setEstado("Pagada");

            repositorioReserva.save(r);

            return "Pago registrado correctamente";
        }

        return "Reserva no encontrada";
    }
    
}