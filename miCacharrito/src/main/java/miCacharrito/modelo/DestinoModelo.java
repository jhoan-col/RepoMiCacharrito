package miCacharrito.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "destinos")
public class DestinoModelo {

    @Id
    @Column(name = "id_destino")
    private String idDestino;

    @Column(name = "nombre_destino", length = 50, nullable = false)
    private String nombreDestino;

    @Column(name = "tarifa_destino")
    private double tarifaDestino;

    public DestinoModelo() {

    }

    public DestinoModelo(String idDestino, String nombreDestino, double tarifaDestino) {
        this.idDestino = idDestino;
        this.nombreDestino = nombreDestino;
        this.tarifaDestino = tarifaDestino;
    }

    public String getIdDestino() {
        return idDestino;
    }

    public void setIdDestino(String idDestino) {
        this.idDestino = idDestino;
    }

    public String getNombreDestino() {
        return nombreDestino;
    }

    public void setNombreDestino(String nombreDestino) {
        this.nombreDestino = nombreDestino;
    }

    public double getTarifaDestino() {
        return tarifaDestino;
    }

    public void setTarifaDestino(double tarifaDestino) {
        this.tarifaDestino = tarifaDestino;
    }
}