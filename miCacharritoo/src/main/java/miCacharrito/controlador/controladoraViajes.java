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

<<<<<<< HEAD
        return v;
=======
        return v;//Panesz  
>>>>>>> Sebastian
    }
    
    
    
    
    
    
    // 1. LISTAR DISPONIBILIDAD (Para la búsqueda de usuarios)
    // Según el texto: "elegir el destino y la fecha, el sistema mostrará un listado de disponibilidad"
    @GetMapping("/listarDisponibilidad/")
    public Object listarDisponibilidad(
            @RequestParam("idDestino") Long idDestino,
            @RequestParam("fecha") LocalDate fecha) {

        // Buscar viajes que coincidan con el destino y la fecha
        List<ViajesModelo> viajes = 
                repositorioViajes.findByIdDestino_IdDestinoAndFecha(idDestino, fecha);

        // Filtrar y dejar solo los que tienen puestos disponibles y cuya fecha sea futura o actual
        List<ViajesModelo> viajesDisponibles = viajes.stream()
                .filter(viaje -> viaje.getPuestosDisponibles() > 0 
                              && !viaje.getFecha().isBefore(LocalDate.now()))
                .collect(java.util.stream.Collectors.toList());

        if (viajesDisponibles.isEmpty()) {
            return "No hay viajes disponibles para esa fecha y destino";
        }

        // Retorna la lista con horas, puestos y automóvil (están dentro del modelo)
        return viajesDisponibles;
    }
    
    // 2. VERIFICAR PUESTOS DISPONIBLES (Para el frontend, devolver mensaje de estado)
    @GetMapping("/verificarPuestos/")
    public Object verificarPuestos(
            @RequestParam("idViaje") Long idViaje) {

        if (!repositorioViajes.existsById(idViaje)) {
            return "Viaje no encontrado";
        }

        ViajesModelo viaje = repositorioViajes.findById(idViaje).get();

        if (viaje.getPuestosDisponibles() > 0) {
            return "Hay " + viaje.getPuestosDisponibles() + " puestos disponibles";
        }

        return "No hay puestos disponibles";
    }
    
    // 3. OBTENER PUESTOS DISPONIBLES (Para la lógica interna/matemática del sistema o admin)
    @GetMapping("/obtenerPuestos/")
    public int obtenerPuestosDisponibles(
            @RequestParam("idViaje") Long idViaje) {

        if (!repositorioViajes.existsById(idViaje)) {
            // Retorna un número o un código que indique error (por ejemplo -1 o 0)
            return 0; 
        }

        ViajesModelo viaje = repositorioViajes.findById(idViaje).get();

        // Retorna estrictamente el número de puestos como un entero (int)
        return viaje.getPuestosDisponibles();
    }

    
}