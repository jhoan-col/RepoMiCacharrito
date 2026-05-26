package miCacharrito.controlador;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.stream.Collectors;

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
    public Object buscarId(@RequestParam("idAdministrador") int idAdministrador) {
        if (repositorioAdministrador.existsById(idAdministrador)) {
            return repositorioAdministrador.findById(idAdministrador).get();
        }
        return "Administrador no encontrado";
    }

    @PostMapping("/guardarAdministrador/")
    public ResponseEntity<AdministradorModelo> guardar(@RequestBody AdministradorModelo a) {
        repositorioAdministrador.save(a);
        return ResponseEntity.ok(a);
    }

    @DeleteMapping("/eliminarAdministrador/")
    public String eliminar(@RequestParam("idAdministrador") int idAdministrador) {
        if (repositorioAdministrador.existsById(idAdministrador)) {
            repositorioAdministrador.deleteById(idAdministrador);
            return "Administrador eliminado";
        }
        return "Administrador no existe";
    }

    @GetMapping("/buscarUsuario/")
    public Object buscarUsuario(@RequestParam("usuario") String usuario) {
        List<AdministradorModelo> a = repositorioAdministrador.findByUsuario(usuario);
        if (a.isEmpty()) {
            return "Administrador no encontrado";
        }
        return a;
    }

    @PostMapping("/login/")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credenciales) {
        String usuario = credenciales.get("usuario");
        String contraseña = credenciales.get("contraseña");
        AdministradorModelo admin = repositorioAdministrador.findByUsuarioAndContraseña(usuario, contraseña);
        if (admin != null) {
            return ResponseEntity.ok(admin);
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Usuario o contraseña incorrectos");
    }

    @GetMapping("/listarReservasDia/")
    public Object listarReservasDia() {
        LocalDate fechaActual = LocalDate.now();
        List<ReservaModelo> reservas = repositorioReserva.findByFechaReserva(fechaActual);
        if (reservas.isEmpty()) {
            return "No hay reservas para hoy";
        }
        return reservas;
    }

    @GetMapping("/listarUsuariosAutomovil/")
    public Object listarUsuariosAutomovil(@RequestParam("idAutomovil") String idAutomovil) {
        List<ReservaModelo> reservas = repositorioReserva.findByIdViaje_IdAutomovil_IdAutomovil(idAutomovil);
        if (reservas.isEmpty()) {
            return "No hay usuarios en este automovil";
        }
        return reservas.stream()
                .map(ReservaModelo::getIdUsuario)
                .distinct()
                .toList();
    }

    @GetMapping("/viajesPorAutomovil/")
    public Object obtenerViajesPorAutomovil(@RequestParam("idAutomovil") String idAutomovil) {
        List<ReservaModelo> reservas = repositorioReserva.findByIdViaje_IdAutomovil_IdAutomovil(idAutomovil);
        if (reservas.isEmpty()) {
            return "No hay viajes para este automóvil";
        }
        return reservas.stream()
                .map(ReservaModelo::getIdViaje)
                .distinct()
                .collect(Collectors.toList());
    }

    @GetMapping("/usuariosPorViaje/")
    public Object obtenerUsuariosPorViaje(@RequestParam("idViaje") Long idViaje) {
        List<ReservaModelo> reservas = repositorioReserva.findByIdViaje_IdViaje(idViaje);
        if (reservas.isEmpty()) {
            return "No hay usuarios para este viaje";
        }
        return reservas.stream()
                .map(reserva -> {
                    UsuarioModelo u = reserva.getIdUsuario();
                    Map<String, Object> usuarioInfo = new HashMap<>();
                    usuarioInfo.put("idUsuario", u.getIdUsuario());
                    usuarioInfo.put("nombre", u.getNombre());
                    usuarioInfo.put("apellidos", u.getApellidos());
                    usuarioInfo.put("cedula", u.getCedula());
                    usuarioInfo.put("telefono", u.getTelefono());
                    usuarioInfo.put("numeroPuesto", reserva.getNumeroPuesto());
                    return usuarioInfo;
                })
                .collect(Collectors.toList());
    }

    @GetMapping("/reservasPorViaje/")
    public List<ReservaModelo> obtenerReservasPorViaje(@RequestParam("idViaje") Long idViaje) {
        return repositorioReserva.findByIdViaje_IdViaje(idViaje);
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

    @PutMapping("/cancelarReservacion/")
    public Object cancelarReservacion(@RequestParam("idReserva") Long idReserva) {
        if (repositorioReserva.existsById(idReserva)) {
            ReservaModelo reserva = repositorioReserva.findById(idReserva).get();
            if (reserva.getEstado().equalsIgnoreCase("Cancelada")) {
                return "Esta reserva ya se cancelo";
            }
            if (reserva.getEstado().equalsIgnoreCase("Pagada")) {
                return "Esta reserva ya se pago, no se puede cancelar";
            }
            if (reserva.getEstado().equalsIgnoreCase("Reservada")) {
                reserva.setEstado("Cancelada");
                repositorioReserva.save(reserva);
                return "Reservacion cancelada correctamente";
            }
            return "Estado de reserva no valido";
        }
        return "Reservacion no encontrada";
    }

    @PostMapping("/realizarReservacion/")
    public Object realizarReservacion(
            @RequestParam("idUsuario") Integer idUsuario,
            @RequestParam("idAdministrador") int idAdministrador,
            @RequestParam("idViaje") Long idViaje) {

        if (!repositorioUsuario.existsById(idUsuario)) {
            return "El usuario no existe, primero debe registrarlo";
        }

        if (!repositorioAdministrador.existsById(idAdministrador)) {
            return "Administrador no encontrado";
        }

        if (!repositorioViaje.existsById(idViaje)) {
            return "Viaje no encontrado";
        }

        ViajesModelo viaje = repositorioViaje.findById(idViaje).get();
        
        double tarifaDestino = viaje.getIdDestino().getTarifaDestino();
        
        int capacidadAutomovil = viaje.getIdAutomovil().getCapacidad();
        
        List<ReservaModelo> reservasExistentes = repositorioReserva.findByIdViaje_IdViaje(idViaje);
        
        if (reservasExistentes.size() >= capacidadAutomovil) {
            return "No hay puestos disponibles para este viaje. Capacidad máxima: " + capacidadAutomovil;
        }
        
        for (ReservaModelo r : reservasExistentes) {
            if (r.getIdUsuario().getIdUsuario().equals(idUsuario)) {
                return "El usuario ya tiene una reserva en este viaje";
            }
        }
        
        int siguientePuesto = 1;
        List<Integer> puestosOcupados = new ArrayList<>();
        
        for (ReservaModelo r : reservasExistentes) {
            puestosOcupados.add(r.getNumeroPuesto());
        }
        
        while (puestosOcupados.contains(siguientePuesto)) {
            siguientePuesto++;
        }

        UsuarioModelo usuario = repositorioUsuario.findById(idUsuario).get();
        AdministradorModelo administrador = repositorioAdministrador.findById(idAdministrador).get();

        ReservaModelo reserva = new ReservaModelo();
        reserva.setIdUsuario(usuario);
        reserva.setIdAdministrador(administrador);
        reserva.setIdViaje(viaje);
        reserva.setEstado("Reservada");
        reserva.setFechaReserva(LocalDate.now());
        reserva.setNumeroPuesto(siguientePuesto);
        reserva.setTotalPagar(tarifaDestino);

        repositorioReserva.save(reserva);

        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("mensaje", "Reserva realizada exitosamente");
        respuesta.put("puestoAsignado", siguientePuesto);
        respuesta.put("totalPagar", tarifaDestino);
        respuesta.put("idReserva", reserva.getIdReserva());

        return respuesta;
    }

    @PutMapping("/modificarReservacion/")
    public Object modificarReservacion(
            @RequestParam("idReserva") Long idReserva,
            @RequestParam(value = "idViaje", required = false) Long idViaje,
            @RequestParam(value = "numeroPuesto", required = false) Integer numeroPuesto,
            @RequestParam(value = "totalPagar", required = false) Double totalPagar) {

        if (!repositorioReserva.existsById(idReserva)) {
            return "Reservacion no encontrada";
        }

        ReservaModelo reserva = repositorioReserva.findById(idReserva).get();

        if (idViaje != null) {
            if (!repositorioViaje.existsById(idViaje)) {
                return "Viaje no encontrado";
            }
            ViajesModelo viaje = repositorioViaje.findById(idViaje).get();
            reserva.setIdViaje(viaje);
        }

        if (numeroPuesto != null) {
            reserva.setNumeroPuesto(numeroPuesto);
        }

        if (totalPagar != null) {
            reserva.setTotalPagar(totalPagar);
        }

        repositorioReserva.save(reserva);
        return "Reservacion modificada correctamente";
    }
}