package miCacharrito.repositorio;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import miCacharrito.modelo.ViajesModelo;

@Repository
public interface ViajesRepositorio 
extends JpaRepository<ViajesModelo, Long>{

    public List<ViajesModelo> findByFecha(LocalDate fecha);

    public List<ViajesModelo> findByPuestosDisponibles(int puestosDisponibles);
    
    //Sebastian - Usuario
    public List<ViajesModelo>
    findByIdDestino_IdDestinoAndFecha(
            Long idDestino,
            LocalDate fecha);

}