package com.example1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Example1Application {

	public static void main(String[] args) {
		 SpringApplication.run(Example1Application.class, args);

        System.out.println("Application started at: " + LocalDateTime.now());

        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
        names.forEach(name -> System.out.println("Hello, " + name + "!"));

        int sum = 0;
        for (int i = 1; i <= 5; i++) {
            sum += i;
        }
        System.out.println("Sum of first 5 numbers: " + sum);

        if (sum > 10) {
            System.out.println("Sum is greater than 10, we are good!");
        } else {
            System.out.println("Sum is small, try adding more numbers.");
        }
    }

}
