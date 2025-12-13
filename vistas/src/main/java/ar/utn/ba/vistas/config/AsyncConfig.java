package ar.utn.ba.vistas.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.util.concurrent.Executor;

@Configuration
@EnableAsync
public class AsyncConfig {
    @Bean(name = "schedulersExecutor")
    public Executor schedulersExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(2);       // Hasta 2 tareas en paralelo inmediatamente
        executor.setMaxPoolSize(5);        // Hasta 5 threads máximo
        executor.setQueueCapacity(10);     // Hasta 10 tareas en cola
        //Si se excede → RejectedExecutionException
        executor.setThreadNamePrefix("scheduler-async-");
        executor.initialize();
        return executor;
    }
}