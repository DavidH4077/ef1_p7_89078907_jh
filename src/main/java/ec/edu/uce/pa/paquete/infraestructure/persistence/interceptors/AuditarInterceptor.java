package ec.edu.uce.pa.paquete.infraestructure.persistence.interceptors;

import java.time.LocalDateTime;

import ec.edu.uce.pa.paquete.domain.model.Auditoria;
import ec.edu.uce.pa.paquete.domain.repository.AuditoriaRepository;
import jakarta.annotation.Priority;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Interceptor
@Auditar
@Priority(Interceptor.Priority.APPLICATION)
public class AuditarInterceptor {

    @Inject
    private AuditoriaRepository auditoriaRepository;

    @AroundInvoke
    public Object procesarAuditoria(InvocationContext context)throws Exception{
        Long ini=System.currentTimeMillis();

        Object resultado=context.proceed();
        try {
            return resultado;
        } finally {
            Long duracion=System.currentTimeMillis()-ini;

            Auditoria aud=new Auditoria();
            aud.setNombreMetodo(context.getMethod().getName());
            aud.setFechaEjecucion(LocalDateTime.now());
            aud.setTiempoEjecucion(duracion);
            this.auditoriaRepository.create(aud);

            System.out.println("Se ha registrado: "+ aud);
        }
    }

}