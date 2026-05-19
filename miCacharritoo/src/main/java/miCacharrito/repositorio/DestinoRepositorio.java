package miCacharrito.repositorio;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import miCacharrito.modelo.DestinoModelo;

@Repository
public interface DestinoRepositorio 
extends JpaRepository<DestinoModelo, String>{

    public List<DestinoModelo> findByNombreDestino(String nombreDestino);

    public List<DestinoModelo> findByTarifaDestino(double tarifaDestino);

}//Maicol