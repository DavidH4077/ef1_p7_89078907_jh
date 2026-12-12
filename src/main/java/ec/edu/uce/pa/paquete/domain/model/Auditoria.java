package ec.edu.uce.pa.paquete.domain.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name="auditorias")
public class Auditoria {
    @Id
    @SequenceGenerator(name="aud_sq",sequenceName="aud_sq_db",allocationSize = 1)
    @GeneratedValue(strategy=GenerationType.SEQUENCE,generator="aud_sq")


    @Column(name="aud_id")
    private Integer id;
    @Column(name="aud_nombre")
    private String nombreMetodo;
    @Column(name="aud_fecha")
    private LocalDateTime fechaEjecucion;
    @Column(name="aud_tiempo")
    private double tiempoEjecucion;
    @Override
    public String toString() {
        return "Auditoria [id=" + id + ", nombreMetodo=" + nombreMetodo + ", fechaEjecucion=" + fechaEjecucion
                + ", tiempoEjecucion=" + tiempoEjecucion + "]";
    }
    
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getNombreMetodo() {
        return nombreMetodo;
    }
    public void setNombreMetodo(String nombreMetodo) {
        this.nombreMetodo = nombreMetodo;
    }
    public LocalDateTime getFechaEjecucion() {
        return fechaEjecucion;
    }
    public void setFechaEjecucion(LocalDateTime fechaEjecucion) {
        this.fechaEjecucion = fechaEjecucion;
    }
    public double getTiempoEjecucion() {
        return tiempoEjecucion;
    }
    public void setTiempoEjecucion(double tiempoEjecucion) {
        this.tiempoEjecucion = tiempoEjecucion;
    }

    

}
