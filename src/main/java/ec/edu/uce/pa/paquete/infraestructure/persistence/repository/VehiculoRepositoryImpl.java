package ec.edu.uce.pa.paquete.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.paquete.domain.model.Vehiculo;
import ec.edu.uce.pa.paquete.domain.repository.VehiculoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class VehiculoRepositoryImpl implements VehiculoRepository{
    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Vehiculo vehiculo) {
        this.entityManager.persist(vehiculo);
    }

    @Override
    public Optional<Vehiculo> read(Integer id) {
        Vehiculo vehiculo=this.entityManager.find(Vehiculo.class,id);
        return Optional.ofNullable(vehiculo);
    }

    @Override
    public void update(Vehiculo vehiculo) {
        this.entityManager.merge(vehiculo);
    }

    @Override
    public void delete(Integer id) {
        Optional<Vehiculo> op1=this.read(id);
        op1.ifPresent(this.entityManager::remove);
    }

    @Override
    public List<Vehiculo> readByPlaca(String placa) {
        TypedQuery<Vehiculo>myQuery=this.entityManager.createQuery("SELECT v FROM Vehiculo v WHERE LOWER(v.placa) LIKE LOWER(:placa)",Vehiculo.class);
        myQuery.setParameter("placa", placa);
        return myQuery.getResultList();
    }

    @Override
    public List<Vehiculo> readByPrecio(double precio) {
        TypedQuery<Vehiculo>myQuery=this.entityManager.createNativeQuery("Select * from vehiculos where p.precio >= precio ", Vehiculo.class);
        myQuery.setParameter("precio", precio);
        return myQuery.getResultList();
    }
/*
    @Override
    public List<Vehiculo> readByFilters(String marca, String modelo, Integer año) {
        CriteriaBuilder myBuilder=this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Vehiculo> myCriteriaQ=myBuilder.createQuery(Vehiculo.class);
        Root<Vehiculo>entidad=myCriteriaQ.from(Vehiculo.class);
        
        List<Predicate> condiciones=new ArrayList<>();

        if (marca!=null) {
            Predicate condicionPlaca=myBuilder.equal(entidad.get("placa"), entidad);
            
            
        }
        if (true) {
            
        }if (true) {
            
        }
        myCriteriaQ.select(entidad).where(condiciones);
       // TypedQuery <Vehiculo> myQuery=this.createQuery(condiciones);
       // return  myQuery.getResultList();
    }*/

}
