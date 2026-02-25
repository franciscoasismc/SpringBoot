package com.proyecto.springboot;

import com.proyecto.springboot.security.RSAKeyProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

// ====================================================================
// Clase principal que carga las configuraciones e inicia la aplicación
// ====================================================================

@SpringBootApplication
@EnableConfigurationProperties(RSAKeyProperties.class)
public class ProyectoSpringBootApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProyectoSpringBootApplication.class, args);
	}
}