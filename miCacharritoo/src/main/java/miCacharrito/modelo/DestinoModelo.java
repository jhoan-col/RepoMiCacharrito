package miCacharrito.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "destino")
public class DestinoModelo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_destino")
    private Integer idDestino;

    @Column(name = "nombre_destino", length = 100, nullable = false, unique = true)
    private String nombreDestino;

    @Column(name = "tarifa_destino", nullable = false)
    private double tarifaDestino;

    public DestinoModelo() {}

    public DestinoModelo(Integer idDestino, String nombreDestino, double tarifaDestino) {
        this.idDestino = idDestino;
        this.nombreDestino = nombreDestino;
        this.tarifaDestino = tarifaDestino;
    }

    public Integer getIdDestino() { return idDestino; }
    public void setIdDestino(Integer idDestino) { this.idDestino = idDestino; }

    public String getNombreDestino() { return nombreDestino; }
    public void setNombreDestino(String nombreDestino) { this.nombreDestino = nombreDestino; }

    public double getTarifaDestino() { return tarifaDestino; }
    public void setTarifaDestino(double tarifaDestino) { this.tarifaDestino = tarifaDestino; }
}