package dds.ar.utn.agregador.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.SchedulingConfigurer;
import org.springframework.scheduling.config.ScheduledTaskRegistrar;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

@Configuration
public class SchedulingConfig implements SchedulingConfigurer {
    @Override
    public void configureTasks(ScheduledTaskRegistrar taskRegistrar) {
        taskRegistrar.setScheduler(taskExecutor());
    }

    private Executor taskExecutor(){
        return Executors.newScheduledThreadPool(1);
    }

    //aca en este ultimo indicamos que podemos establecer hasta X hilos
    //la cantidad de hilos la podemos indicar en el properties

    // idealmente es un hilo por cada cronJob
    // el tema es que si tengo 500 cronjobs, no puedo tener 500 hilos, esto es muy costoso

    //esto creo que es asi:

    //el metodo que ocupa el hilo (o sea, el cronjob) puede ser SINCRONICO O ASICRONICO
    //si es sincronico, ocupa el hilo, ejecuta y lo libera, internamente no se desaloja
        //un cronjob sincronico seria meter todos los hechos en las colecciones, por ejemplo
    //si es asincronico, probablemente springboot lo desaloje varias veces porque puede durar indefinidamente
        //un cronjob asincronico puede ser consumir una api

    //creo que springboot planifica internamente como un kernel los cronjobs para los hilos disponibles (maximos cpus disponibles)
    // o sea, sprinboot garantiza multiprogramacion
    // si yo defino mas de un hilo, probablemente tambien haya multiprocesamiento

    //yo puedo hacer que consumir una api sea bloqueante o no
        //con block lo bloqueo
        //con mono indico que puede ser asincronico y que conviene ir desalojandolo

    //o capaz que no, capaz que
        //mono indica respuesta asincronica y flux indica multihilos dentro del metodo
        //capaz recien cuando trabajo con flux es que establezco que dentro de ese metodo hay muchos flujos de ejecucion para que compartan el hilo (y cada flux hace una llamada)


}
