package miCacharrito.controlador;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import miCacharrito.modelo.AdministradorModelo;
import miCacharrito.modelo.ReservaModelo;
import miCacharrito.modelo.UsuarioModelo;
import miCacharrito.modelo.ViajesModelo;

import miCacharrito.repositorio.AdministradorRepositorio;
import miCacharrito.repositorio.ReservaRepositorio;
import miCacharrito.repositorio.UsuarioRepositorio;
import miCacharrito.repositorio.ViajesRepositorio;

@RestController
@RequestMapping("/administrador/a/")
@CrossOrigin(origins = "http://localhost:4200/")
public class controladoraAdministrador { 

    @Autowired
    private AdministradorRepositorio repositorioAdministrador;

    @Autowired
    private ReservaRepositorio repositorioReserva;

    @Autowired
    private UsuarioRepositorio repositorioUsuario;

    @Autowired
    private ViajesRepositorio repositorioViaje;

    @GetMapping("/listarTodo/")
    public List<AdministradorModelo> mostrarTodos() {

        return repositorioAdministrador.findAll();
    }

    @GetMapping("/buscarId/")
    public Object buscarId(
            @RequestParam("idAdministrador")
            int idAdministrador) {

        if (repositorioAdministrador.existsById(idAdministrador)) {

            return repositorioAdministrador.findById(idAdministrador).get();
        }

        return "Administrador no encontrado";
    }

    @PostMapping("/guardarAdministrador/")
    public ResponseEntity<AdministradorModelo> guardar(
            @RequestBody AdministradorModelo a) {

        repositorioAdministrador.save(a);

        return ResponseEntity.ok(a);
    }

    @DeleteMapping("/eliminarAdministrador/")
    public String eliminar(
            @RequestParam("idAdministrador")
            int idAdministrador) {

        if (repositorioAdministrador.existsById(idAdministrador)) {

            repositorioAdministrador.deleteById(idAdministrador);

            return "Administrador eliminado";
        }

        return "Administrador no existe";
    }

    @GetMapping("/buscarUsuario/")
    public Object buscarUsuario(
            @RequestParam("usuario")
            String usuario) {

        List<AdministradorModelo> a =
                repositorioAdministrador.findByUsuario(usuario);

        if (a.isEmpty()) {

            return "Administrador no encontrado";
        }

        return a;
    }

    // LOGIN
    @PostMapping("/login/")
    public ResponseEntity<?> login(
            @RequestBody Map<String, String> credenciales) {

        String usuario =
                credenciales.get("usuario");

        String contraseña =
                credenciales.get("contraseña");

        AdministradorModelo admin =
                repositorioAdministrador
                .findByUsuarioAndContraseña(
                        usuario,
                        contraseña);

        if (admin != null) {

            return ResponseEntity.ok(admin);
        }

        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body("Usuario o contraseña incorrectos");
    }

    // Listar reservas del dia
    @GetMapping("/listarReservasDia/")
    public Object listarReservasDia() {

        LocalDate fechaActual =
                LocalDate.now();

        List<ReservaModelo> reservas =
                repositorioReserva
                .findByFechaReserva(fechaActual);

        if (reservas.isEmpty()) {

            return "No hay reservas para hoy";
        }

        return reservas;
    }

    // Listar usuarios de un automovil
    @GetMapping("/listarUsuariosAutomovil/")
    public Object listarUsuariosAutomovil(
            @RequestParam("idAutomovil")
            String idAutomovil) {

        List<ReservaModelo> reservas =
                repositorioReserva
                .findByIdViaje_IdAutomovil_IdAutomovil(
                        idAutomovil);

        if (reservas.isEmpty()) {

            return "No hay usuarios en este automovil";
        }

        return reservas.stream()
                .map(ReservaModelo::getIdUsuario)
                .distinct()
                .toList();
    }

    // Registrar pago de una reserva
    @PutMapping("/registrarPago/")
    public Object registrarPago(
            @RequestParam("idReserva")
            Long idReserva) {

        if (repositorioReserva.existsById(idReserva)) {

            ReservaModelo reserva =
                    repositorioReserva.findById(idReserva).get();

            reserva.setEstado("Pagada");

            repositorioReserva.save(reserva);

            return "Pago registrado correctamente";
        }

        return "Reserva no encontrada";
    }

    // Cancelar reservacion
    @PutMapping("/cancelarReservacion/")
    public Object cancelarReservacion(
            @RequestParam("idReserva")
            Long idReserva) {

        if (repositorioReserva.existsById(idReserva)) {

            ReservaModelo reserva =
                    repositorioReserva.findById(idReserva).get();

            // Validar si ya esta cancelada
            if (reserva.getEstado().equalsIgnoreCase("Cancelada")) {

                return "Esta reserva ya se cancelo";
            }

            // Validar si ya esta pagada
            if (reserva.getEstado().equalsIgnoreCase("Pagada")) {

                return "Esta reserva ya se pago, no se puede cancelar";
            }

            // Solo se cancela si esta reservada
            if (reserva.getEstado().equalsIgnoreCase("Reservada")) {

                reserva.setEstado("Cancelada");

                repositorioReserva.save(reserva);

                return "Reservacion cancelada correctamente";
            }

            return "Estado de reserva no valido";
        }

        return "Reservacion no encontrada";
    }

    // Realizar reservacion a un usuario
    @PostMapping("/realizarReservacion/")
    public Object realizarReservacion(
            @RequestParam("idUsuario")
            String idUsuario,

            @RequestParam("idAdministrador")
            int idAdministrador,

            @RequestParam("idViaje")
            Long idViaje,

            @RequestParam("numeroPuesto")
            int numeroPuesto,

            @RequestParam("totalPagar")
            double totalPagar) {

        // Validar usuario
        if (!repositorioUsuario.existsById(idUsuario)) {

            return "El usuario no existe, primero debe registrarlo";
        }

        // Validar administrador
        if (!repositorioAdministrador.existsById(idAdministrador)) {

            return "Administrador no encontrado";
        }

        // Validar viaje
        if (!repositorioViaje.existsById(idViaje)) {

            return "Viaje no encontrado";
        }

        UsuarioModelo usuario =
                repositorioUsuario.findById(idUsuario).get();

        AdministradorModelo administrador =
                repositorioAdministrador.findById(idAdministrador).get();

        ViajesModelo viaje =
                repositorioViaje.findById(idViaje).get();

        ReservaModelo reserva =
                new ReservaModelo();

        reserva.setIdUsuario(usuario);

        reserva.setIdAdministrador(administrador);

        reserva.setIdViaje(viaje);

        reserva.setEstado("Reservada");

        reserva.setFechaReserva(LocalDate.now());

        reserva.setNumeroPuesto(numeroPuesto);

        reserva.setTotalPagar(totalPagar);

        repositorioReserva.save(reserva);

        return "Reservacion realizada correctamente";
    }

    // Modificar datos de una reservacion
    @PutMapping("/modificarReservacion/")
    public Object modificarReservacion(

            @RequestParam("idReserva")
            Long idReserva,

            @RequestParam(
                    value = "idViaje",
                    required = false)
            Long idViaje,

            @RequestParam(
                    value = "numeroPuesto",
                    required = false)
            Integer numeroPuesto,

            @RequestParam(
                    value = "totalPagar",
                    required = false)
            Double totalPagar) {

        // Validar reserva
        if (!repositorioReserva.existsById(idReserva)) {

            return "Reservacion no encontrada";
        }

        ReservaModelo reserva =
                repositorioReserva.findById(idReserva).get();

        // Modificar viaje
        if (idViaje != null) {

            if (!repositorioViaje.existsById(idViaje)) {

                return "Viaje no encontrado";
            }

            ViajesModelo viaje =
                    repositorioViaje.findById(idViaje).get();

            reserva.setIdViaje(viaje);
        }

        // Modificar puesto
        if (numeroPuesto != null) {

            reserva.setNumeroPuesto(numeroPuesto);
        }

        // Modificar total
        if (totalPagar != null) {

            reserva.setTotalPagar(totalPagar);
        }

        repositorioReserva.save(reserva);

        return "Reservacion modificada correctamente";
    }
}