package dds.ar.utn.estatica;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class EstaticaApplication {
	//Esto es lo que levanta el servidor
	public static void main(String[] args) {
		SpringApplication.run(EstaticaApplication.class, args);
	}

}
//Que le pueden pedir a la fuente estatica?
//1. Servir datos existentes, ya sean todos los hechos o uno solo
//2. Exigir eliminacion de hechos de las fuentes (MOD directo?)
//3? Las colecciones son un caso dudoso.