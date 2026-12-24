package ua.davairazom;

import org.springframework.boot.SpringApplication;

public class TestDavaiRazomApplication {

	public static void main(String[] args) {
		SpringApplication.from(DavaiRazomApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
