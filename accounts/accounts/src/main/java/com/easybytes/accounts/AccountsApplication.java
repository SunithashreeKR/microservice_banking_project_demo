package com.easybytes.accounts;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.ExternalDocumentation;

@SpringBootApplication
@EnableJpaAuditing(auditorAwareRef = "auditAwareImpl")
//Here we are telling to Springboot fram work please activate the JPAaudit please reverage the bean

@OpenAPIDefinition(
		info = @Info(
				title = "accounts microservices REST API Documentation",
				description = "EazyBank Accounts microservices Rest API Documentation",
				version = "v1",
				contact = @Contact(
						name = "Sunithashree",
						email = "sunithakraj123@gmail.com",
						url = "https://www.easybytes.com"
				),
		license = @License(
				name = "Apache 2.0",
		        url = "https://www.easybytes.com/swagger-ui.html"
          )
		),
				externalDocs = @ExternalDocumentation (
						description = "EazyBank Accounts microservice Rest API Documentation",
		                url = "https://www.easybytes.com/swagger-ui.html"
)
)
public class AccountsApplication {

	public static void main(String[] args) {
		SpringApplication.run(AccountsApplication.class, args);
	}

}
