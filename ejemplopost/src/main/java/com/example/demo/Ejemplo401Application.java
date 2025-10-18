package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Ejemplo401Application {

	public static void main(String[] args) {
		SpringApplication.run(Ejemplo401Application.class, args);
	}
	@Bean
    public ServletRegistrationBean<MiServlet4> miServletRegistration() {
        ServletRegistrationBean<MiServlet4> registrationBean =
                new ServletRegistrationBean<>(new MiServlet4(), "/holacuatro");
        return registrationBean;
    }
}
