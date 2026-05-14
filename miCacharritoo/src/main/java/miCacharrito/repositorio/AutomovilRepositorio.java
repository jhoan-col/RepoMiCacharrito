package miCacharrito.repositorio;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import miCacharrito.modelo.AutomovilModelo;

@Repository
public interface AutomovilRepositorio 
extends JpaRepository<AutomovilModelo, String>{

    public List<AutomovilModelo> findByCapacidad(int capacidad);

    public List<AutomovilModelo> findByNumeroAutomovil(int numeroAutomovil);

}