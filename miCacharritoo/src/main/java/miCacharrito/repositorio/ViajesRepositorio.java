package miCacharrito.repositorio;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import miCacharrito.modelo.ViajesModelo;

@Repository
public interface ViajesRepositorio extends JpaRepository<ViajesModelo, Long> {
    List<ViajesModelo> findByFecha(LocalDate fecha);
    List<ViajesModelo> findByIdAutomovil_IdAutomovil(Integer idAutomovil);
    List<ViajesModelo> findByPuestosDisponibles(int puestosDisponibles);
    List<ViajesModelo> findByIdDestino_IdDestino(Integer idDestino);
}