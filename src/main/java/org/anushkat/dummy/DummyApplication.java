package org.anushkat.dummy;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DummyApplication {

	public static void main(String[] args) {
		System.out.println("hello world");
		System.out.println(MyController.printname());
		SpringApplication.run(DummyApplication.class, args);
	}

}
