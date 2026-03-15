package com.example.demo;

import com.example.demo.model.Category;
import com.example.demo.repository.CategoryRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@Bean
	CommandLineRunner seedCategoryData(CategoryRepository categoryRepository) {
		return args -> {
			if (categoryRepository.count() == 0) {
				Category laptop = new Category();
				laptop.setName("Laptop");

				Category phone = new Category();
				phone.setName("Dien thoai");

				categoryRepository.save(laptop);
				categoryRepository.save(phone);
			}
		};
	}

}
