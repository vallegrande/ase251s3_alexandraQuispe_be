package vallegrande.edu.pe.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class AlexandraQuispeApplication {

	public static void main(String[] args) {
		SpringApplication.run(AlexandraQuispeApplication.class, args);
	}

	@GetMapping("/holaMundo")
	public String Hola(@RequestParam(value="nombre", defaultValue = "Mundo Ale!!!!") String nombre){
		return String.format("Hola %s!", nombre);
	}
}
