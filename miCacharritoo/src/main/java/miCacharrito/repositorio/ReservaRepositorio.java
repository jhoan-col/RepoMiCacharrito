package miCacharrito.repositorio;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import miCacharrito.modelo.ReservaModelo;

@Repository
public interface ReservaRepositorio
extends JpaRepository<ReservaModelo, Long>{

    public List<ReservaModelo> findByEstado(String estado);

    public List<ReservaModelo> findByFechaReserva(LocalDate fechaReserva);

    @Query("""
           SELECT MAX(r.numeroPuesto)
           FROM ReservaModelo r
           WHERE r.idViaje.idViaje = :idViaje
           """)
    Integer obtenerUltimoPuesto(Long idViaje);
}