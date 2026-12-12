package ec.edu.uce.pa.paquete;

import java.time.LocalDateTime;
import java.util.List;

import ec.edu.uce.pa.paquete.application.VehiculoService;
import ec.edu.uce.pa.paquete.domain.model.Vehiculo;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {
    @Inject
    private VehiculoService vehiculoService;
    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }
    @Override
    public int run(String... args) throws Exception {
        System.out.println("Hello Quarkus");

        Vehiculo v1=new Vehiculo();
        v1.setPlaca("PSK-092");
        v1.setMarca("Toyota");
        v1.setPrecio(30000.0);
        v1.setAño(2003);
        v1.setFechaRegistro(LocalDateTime.now());


        Vehiculo v2=new Vehiculo();
        v2.setPlaca("PSK-093");
        v2.setMarca("Toyota");
        v2.setPrecio(30000.0);
        v2.setAño(2003);
        v2.setFechaRegistro(LocalDateTime.now());
        
        //CRUD Vehiculo
        this.vehiculoService.guardar(v1);
        this.vehiculoService.guardar(v2);

        this.vehiculoService.leer(v1.getId());

        v1.setAño(2005);
        this.vehiculoService.actualizar(v2);

        this.vehiculoService.eliminar(v2.getId());

        //JPQL
        List<Vehiculo>buscarPorPlaca=this.vehiculoService.readByPlaca("PSK-092");
        buscarPorPlaca.forEach(System.out::println);


        return 0;
    }

}
