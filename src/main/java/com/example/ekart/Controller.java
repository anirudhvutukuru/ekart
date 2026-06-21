package com.example.ekart;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static com.example.ekart.Storage.products;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
public class Controller {

    private static final Logger log =
            LoggerFactory.getLogger(Controller.class);



        @GetMapping("/hello")
        public String sayHello() {
            return "Hello, World!";
        }

        @GetMapping("/hello/{name}")
        public String sayHelloToName(@PathVariable String name) {
            return "Hello, " + name + "!";
        }

        @GetMapping("/products")
        public List<Product> getProduct() {
            log.info("Fetching all products");
            return products;
        }

        @GetMapping("/products/{id}")
        public Product getProductById(@PathVariable int id) {
            log.info("Fetching product with id {}", id);
            for (Product product : products) {
                if (product.getId() == id) {
                    return product;
                }
            }
            log.warn("Product not found with id {}", id);
            return null; // or throw an exception if product not found
        }

        @PostMapping("/products")
        public String addProduct(@RequestBody Product product) {
            log.info("Received request to add product {}", product.getName());


            for (Product p : products) {
                if (p.getId() == product.getId()) {
                    log.warn("Product already exists with id {}",
                            product.getId());
                    return "Product with id " + product.getId() + " already exists";
                }
            }

            products.add(product);
            log.info("Product added successfully with id {} and body {}", product.getId(), product);
            return "Product added successfully";
        }

        @DeleteMapping("/products/{id}")
        public String deleteProduct(@PathVariable int id) {
            log.info("Delete request received for id {}", id);


            for (Product product : products) {

                if (product.getId() == id) {
                    products.remove(product);
                    log.info("Product deleted successfully with id {}", id);
                    return "Product deleted successfully";
                }
            }
            log.warn("Product not found with id {}", id);


            return "Product not found";
        }


}
