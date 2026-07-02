package com.zedev.boxmusic;

import com.zedev.boxmusic.principal.Principal;
import org.checkerframework.checker.units.qual.A;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BoxmusicApplication implements CommandLineRunner {

	@Autowired
	private Principal principal;


	public static void main(String[] args) {
		SpringApplication.run(BoxmusicApplication.class, args);
	}

	@Override
	public void run(String... args) {
		principal.exibeMenu();
	}
}
