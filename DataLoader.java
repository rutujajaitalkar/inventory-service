package com.example.inventoryservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

	@Autowired
	private ProductRepository productRepository;

	@Override
	public void run(String... args) {
		productRepository.save(createProduct("Notebook", 12));
		productRepository.save(createProduct("Pen Set", 5));
		productRepository.save(createProduct("USB Cable", 9));
		productRepository.save(createProduct("Mouse Pad", 14));
		productRepository.save(createProduct("Sticky Notes", 3));
		productRepository.save(createProduct("Headphones", 80));
		productRepository.save(createProduct("Monitor", 200));
		productRepository.save(createProduct("Webcam", 45));
	}

	private Product createProduct(String name, double price) {
		Product product = new Product();
		product.setName(name);
		product.setPrice(price);
		return product;
	}
}
