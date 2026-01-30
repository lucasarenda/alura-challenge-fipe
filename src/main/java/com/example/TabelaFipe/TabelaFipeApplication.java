package com.example.TabelaFipe;

import com.example.TabelaFipe.Principal.Principal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TabelaFipeApplication {

	public static void main(String[] args) {
		SpringApplication.run(TabelaFipeApplication.class, args);
		Principal principal = new Principal();
		principal.exibeMenu();
	}
}
