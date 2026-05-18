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
import miCacharrito.repositorio.AdministradorRepositorio;
import miCacharrito.repositorio.ReservaRepositorio;

@RestController
@RequestMapping("/administrador/a/")
@CrossOrigin(origins = "http://localhost:4200/")
public class controladoraAdministrador {

    @Autowired
    private AdministradorRepositorio repositorioAdministrador;

    @Autowired
    private ReservaRepositorio repositorioReserva;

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

    // LOGIN
    @PostMapping("/login/")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credenciales) {
        
        String usuario = credenciales.get("usuario");
        String contraseña = credenciales.get("contraseña");

        AdministradorModelo admin =
                repositorioAdministrador.findByUsuarioAndContraseña(usuario, contraseña);

        if (admin != null) {
            return ResponseEntity.ok(admin);
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body("Usuario o contraseña incorrectos");
    }

    // Listar reservas del dia
    @GetMapping("/listarReservasDia/")
    public Object listarReservasDia() {

        LocalDate fechaActual = LocalDate.now();

        List<ReservaModelo> reservas =
                repositorioReserva.findByFechaReserva(fechaActual);

        if (reservas.isEmpty()) {
            return "No hay reservas para hoy";
        }

        return reservas;
    }

    // Listar usuarios de un automovil
    @GetMapping("/listarUsuariosAutomovil/")
    public Object listarUsuariosAutomovil(
            @RequestParam("idAutomovil") String idAutomovil) {

        List<ReservaModelo> reservas =
                repositorioReserva
                .findByIdViaje_IdAutomovil_IdAutomovil(idAutomovil);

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
            @RequestParam("idReserva") Long idReserva) {

        if (repositorioReserva.existsById(idReserva)) {

            ReservaModelo reserva =
                    repositorioReserva.findById(idReserva).get();

            reserva.setEstado("Pagada");

            repositorioReserva.save(reserva);

            return "Pago registrado correctamente";
        }

        return "Reserva no encontrada";
    }//Pan de queso

}