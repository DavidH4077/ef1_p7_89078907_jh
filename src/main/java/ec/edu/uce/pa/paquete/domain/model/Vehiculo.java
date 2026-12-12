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
@Table(name="vehiculos")
public class Vehiculo {
    @Id
    @SequenceGenerator(name="vehc_sq",sequenceName="vehc_sq_db",allocationSize = 1)
    @GeneratedValue(strategy=GenerationType.SEQUENCE,generator="vehc_sq")

    @Column(name="vehc_id")
    private Integer id;
    @Column(name="vehc_placa")
    private String placa;
    @Column(name="vehc_marca")
    private String marca;
    @Column(name="vehc_precio")
    private double precio;
    @Column(name="vehc_año")
    private Integer año;
    @Column(name="vehc_fecha")
    private LocalDateTime fechaRegistro;
    
    @Override
    public String toString() {
        return "Vehiculo [id=" + id + ", placa=" + placa + ", marca=" + marca + ", precio=" + precio + ", año=" + año
                + ", fechaRegistro=" + fechaRegistro + "]";
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public Integer getAño() {
        return año;
    }

    public void setAño(Integer año) {
        this.año = año;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    
    
}
