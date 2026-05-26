package miCacharrito.controlador;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import miCacharrito.modelo.UsuarioModelo;
import miCacharrito.modelo.ReservaModelo;
import miCacharrito.modelo.ViajesModelo;
import miCacharrito.repositorio.UsuarioRepositorio;
import miCacharrito.repositorio.ReservaRepositorio;
import miCacharrito.repositorio.ViajesRepositorio;
import Util.CifrarContrasena;

@RestController
@RequestMapping("/usuario/u/")
@CrossOrigin(origins = "http://localhost:4200/")
public class controladoraUsuario {

    @Autowired
    private UsuarioRepositorio repositorioUsuario;

    @Autowired
    private ReservaRepositorio repositorioReserva;

    @Autowired
    private ViajesRepositorio repositorioViajes;

    @GetMapping("/listarTodo/")
    public List<UsuarioModelo> mostrarTodos() {
        return repositorioUsuario.findAll();
    }

    @GetMapping("/buscarId/")
    public Object buscarId(@RequestParam("idUsuario") int idUsuario) {
        if (repositorioUsuario.existsById(idUsuario)) {
            return repositorioUsuario.findById(idUsuario).get();
        }
        return "Usuario no encontrado";
    }

    @GetMapping("/buscarCedula/")
    public Object buscarCedula(@RequestParam("cedula") String cedula) {
        UsuarioModelo u = repositorioUsuario.findByCedula(cedula);
        if (u != null) {
            return u;
        }
        return "Usuario no encontrado";
    }

    @PostMapping("/guardarUsuario/")
    public ResponseEntity<?> guardar(@RequestBody UsuarioModelo u) {
        try {
            UsuarioModelo usuarioExistente = repositorioUsuario.findByCedula(u.getCedula());
            
            if (usuarioExistente != null) {
                usuarioExistente.setContraseña(null);
                return ResponseEntity.ok(usuarioExistente);
            }
            
            u.setIdUsuario(null);
            if (u.getContraseña() != null && !u.getContraseña().isEmpty()) {
                u.setContraseña(CifrarContrasena.cifrar(u.getContraseña()));
            }
            UsuarioModelo usuarioGuardado = repositorioUsuario.save(u);
            usuarioGuardado.setContraseña(null);
            return ResponseEntity.ok(usuarioGuardado);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error al guardar el usuario");
        }
    }

    @PutMapping("/actualizarUsuario/")
    public Object actualizar(@RequestParam("idUsuario") int idUsuario,
                             @RequestBody UsuarioModelo u) {
        if (repositorioUsuario.existsById(idUsuario)) {
            u.setIdUsuario(idUsuario);
            if (u.getContraseña() != null && !u.getContraseña().isEmpty()) {
                u.setContraseña(CifrarContrasena.cifrar(u.getContraseña()));
            }
            repositorioUsuario.save(u);
            u.setContraseña(null);
            return ResponseEntity.ok(u);
        }
        return "Usuario no encontrado";
    }

    @DeleteMapping("/eliminarUsuario/")
    public String eliminar(@RequestParam("idUsuario") int idUsuario) {
        if (repositorioUsuario.existsById(idUsuario)) {
            repositorioUsuario.deleteById(idUsuario);
            return "Usuario eliminado";
        }
        return "Usuario no existe";
    }

    @GetMapping("/buscarViaje/")
    public Object buscarViaje(@RequestParam("destino") String destino,
                              @RequestParam("fecha") LocalDate fecha) {
        List<ViajesModelo> todos = repositorioViajes.findByFecha(fecha);
        List<ViajesModelo> resultado = new ArrayList<>();
        for (ViajesModelo v : todos) {
            if (v.getIdDestino().getNombreDestino()
                    .equalsIgnoreCase(destino)) {
                resultado.add(v);
            }
        }
        if (resultado.isEmpty()) {
            return "No hay viajes disponibles";
        }
        return resultado;
    }

    @PostMapping("/realizarReserva/")
    public Object realizarReserva(@RequestParam("idUsuario") int idUsuario,
                                  @RequestBody ReservaModelo r) {
        if (repositorioUsuario.existsById(idUsuario)) {
            UsuarioModelo u = repositorioUsuario.findById(idUsuario).get();
            r.setIdUsuario(u);
            r.setEstado("Confirmada");
            repositorioReserva.save(r);
            return ResponseEntity.ok(r);
        }
        return "Usuario no encontrado";
    }

    @GetMapping("/consultarReserva/")
    public Object consultarReserva(@RequestParam("idUsuario") int idUsuario) {
        if (repositorioUsuario.existsById(idUsuario)) {
            List<ReservaModelo> todas = repositorioReserva.findAll();
            List<ReservaModelo> reservas = new ArrayList<>();
            for (ReservaModelo r : todas) {
                if (r.getIdUsuario().getIdUsuario() == idUsuario) {
                    reservas.add(r);
                }
            }
            if (reservas.isEmpty()) {
                return "No tiene reservas";
            }
            return reservas;
        }
        return "Usuario no encontrado";
    }

    @PutMapping("/cancelarReserva/")
    public Object cancelarReserva(@RequestParam("idReserva") Long idReserva,
                                  @RequestParam("idUsuario") int idUsuario) {
        if (repositorioReserva.existsById(idReserva)) {
            ReservaModelo r = repositorioReserva.findById(idReserva).get();
            if (r.getIdUsuario().getIdUsuario() == idUsuario) {
                r.setEstado("Cancelada");
                repositorioReserva.save(r);
                return "Reserva cancelada";
            }
            return "Esta reserva no pertenece al usuario";
        }
        return "Reserva no encontrada";
    }

    @PostMapping("/login/")
    public Object login(@RequestBody UsuarioModelo loginData) {
        String usuario = loginData.getUsuario();
        String contrasena = loginData.getContraseña();
        
        UsuarioModelo usuarioEncontrado = repositorioUsuario.findByUsuario(usuario);
        
        if (usuarioEncontrado != null && 
            CifrarContrasena.verificar(contrasena, usuarioEncontrado.getContraseña())) {
            usuarioEncontrado.setContraseña(null);
            return ResponseEntity.ok(usuarioEncontrado);
        }
        return "Usuario o contraseña incorrectos";
    }
}