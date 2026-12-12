package ec.edu.uce.pa.paquete.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.paquete.domain.model.Vehiculo;

public interface VehiculoRepository {
    public void create(Vehiculo vehiculo);
    public Optional<Vehiculo>read(Integer id);
    public void update(Vehiculo vehiculo);
    public void delete(Integer id);

    public List<Vehiculo>readByPlaca(String placa );
    public List<Vehiculo>readByPrecio(double precio);
    //public List<Vehiculo> readByFilters(String marca,String modelo,Integer año);

}
