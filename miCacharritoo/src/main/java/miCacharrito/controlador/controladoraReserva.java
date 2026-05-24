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
                repositorioReserva.findByEstado(
                        estado);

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
                repositorioReserva.findByFechaReserva(
                        fechaReserva);

        if (r.isEmpty()) {

            return "No se encontraron reservas";
        }

        return r;
    }

    
    @GetMapping("/consultarReserva/")
    public Object consultarReserva(
            @RequestParam("idReserva") Long idReserva) {

        if (repositorioReserva.existsById(idReserva)) {

            return repositorioReserva.findById(idReserva).get();
        }

        return "Reserva no encontrada";
    }

    /*
     * CANCELAR RESERVA
     * SOLO SI ESTA EN ESTADO ASIGNADO
     */
    @PutMapping("/cancelarReserva/")
    public String cancelarReserva(
            @RequestParam("idReserva") Long idReserva) {

        if (!repositorioReserva.existsById(idReserva)) {

            return "Reserva no encontrada";
        }

        ReservaModelo reserva =
                repositorioReserva.findById(idReserva)
                        .get();

        if (!reserva.getEstado().equalsIgnoreCase("asignado")) {

            return "no se puede cancelar la reserva por que esta pagado o cancelado";
        }

        reserva.setEstado("cancelado");

        repositorioReserva.save(reserva);

        return "Reserva cancelada correctamente";
    }
}