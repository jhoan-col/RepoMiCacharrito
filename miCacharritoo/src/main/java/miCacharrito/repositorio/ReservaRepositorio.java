package miCacharrito.repositorio;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import miCacharrito.modelo.ReservaModelo;

@Repository
public interface ReservaRepositorio extends JpaRepository<ReservaModelo, Long> {
    List<ReservaModelo> findByFechaReserva(LocalDate fechaReserva);
    List<ReservaModelo> findByIdViaje_IdAutomovil_IdAutomovil(String idAutomovil);
    List<ReservaModelo> findByIdViaje_IdViaje(Long idViaje);
    List<ReservaModelo> findByEstado(String estado);
}