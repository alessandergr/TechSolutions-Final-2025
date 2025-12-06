package com.techsolutions; // <--- ESTA LÍNEA ES LA MAGIA QUE FALTABA

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
// Le decimos explícitamente dónde buscar tus carpetas antiguas
@ComponentScan(basePackages = {"patron", "Controller", "service", "DAO", "app"})
public class TechSolutionsApplication {

    public static void main(String[] args) {
        SpringApplication.run(TechSolutionsApplication.class, args);
        System.out.println("--- ¡SISTEMA TECHSOLUTIONS INICIADO CON ÉXITO! ---");
    }
}