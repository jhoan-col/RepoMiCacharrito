package miCacharrito.modelo;

import java.time.LocalDate;
import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "viajes")
public class ViajesModelo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_viaje")
    private Long idViaje;

    @ManyToOne
    @JoinColumn(name = "id_automovil", referencedColumnName = "id_automovil")
    private AutomovilModelo idAutomovil;

    @ManyToOne
    @JoinColumn(name = "id_destino", referencedColumnName = "id_destino")
    private DestinoModelo idDestino;

    @Column(name = "fecha")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate fecha;

    @Column(name = "hora_salida")
    private LocalTime horaSalida;

    @Column(name = "puestos_disponibles")
    private int puestosDisponibles;

    public ViajesModelo() {

    }

    public ViajesModelo(AutomovilModelo idAutomovil, DestinoModelo idDestino,
                        LocalDate fecha, LocalTime horaSalida, int puestosDisponibles) {

        this.idAutomovil = idAutomovil;
        this.idDestino = idDestino;
        this.fecha = fecha;
        this.horaSalida = horaSalida;
        this.puestosDisponibles = puestosDisponibles;
    }

    public Long getIdViaje() {
        return idViaje;
    }

    public void setIdViaje(Long idViaje) {
        this.idViaje = idViaje;
    }

    public AutomovilModelo getIdAutomovil() {
        return idAutomovil;
    }

    public void setIdAutomovil(AutomovilModelo idAutomovil) {
        this.idAutomovil = idAutomovil;
    }

    public DestinoModelo getIdDestino() {
        return idDestino;
    }

    public void setIdDestino(DestinoModelo idDestino) {
        this.idDestino = idDestino;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public LocalTime getHoraSalida() {
        return horaSalida;
    }

    public void setHoraSalida(LocalTime horaSalida) {
        this.horaSalida = horaSalida;
    }

    public int getPuestosDisponibles() {
        return puestosDisponibles;
    }

    public void setPuestosDisponibles(int puestosDisponibles) {
        this.puestosDisponibles = puestosDisponibles;
    }
}