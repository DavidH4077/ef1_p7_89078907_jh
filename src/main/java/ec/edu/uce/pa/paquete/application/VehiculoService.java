package ec.edu.uce.pa.paquete.application;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.paquete.domain.model.Vehiculo;
import ec.edu.uce.pa.paquete.domain.repository.VehiculoRepository;
import ec.edu.uce.pa.paquete.infraestructure.persistence.interceptors.Auditar;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class VehiculoService {
    @Inject
    private VehiculoRepository vehiculoRepository;
    
    @Auditar
    public void guardar(Vehiculo vehiculo){
        this.vehiculoRepository.create(vehiculo);
    }
    @Auditar
    public Optional<Vehiculo>leer(Integer id){
        return this.vehiculoRepository.read(id);
    }
    @Auditar
    public void actualizar(Vehiculo vehiculo){
        this.vehiculoRepository.update(vehiculo);
    }
    @Auditar
    public void eliminar(Integer id){
        this.vehiculoRepository.delete(id);
    }

    public List<Vehiculo>readByPlaca(String placa ){
        return this.vehiculoRepository.readByPlaca(placa);
    }

    public List<Vehiculo>readByPrecio(double precio){
        return this.vehiculoRepository.readByPrecio(precio);
    }






}
