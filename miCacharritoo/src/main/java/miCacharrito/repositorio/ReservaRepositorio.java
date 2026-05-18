package miCacharrito.repositorio;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import miCacharrito.modelo.ReservaModelo;

@Repository
public interface ReservaRepositorio 
extends JpaRepository<ReservaModelo, Long>{

    public List<ReservaModelo> findByEstado(String estado);

    public List<ReservaModelo> findByFechaReserva(LocalDate fechaReserva);

    // Listar usuarios de un automovil
    public List<ReservaModelo> findByIdViaje_IdAutomovil_IdAutomovil(String idAutomovil);

}