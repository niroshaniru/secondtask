package com.example.demo.runner;

import com.example.demo.entity.Customer;
import com.example.demo.entity.Order;
import com.example.demo.repository.CustomerRepository;
import com.example.demo.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class MyRunner implements CommandLineRunner {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Override
    public void run(String... args) throws Exception {
        // Create a new Customer
        Customer customer = new Customer("John Doe");

        // Create Orders
        Order order1 = new Order("Laptop", customer);
        Order order2 = new Order("Smartphone", customer);
        Order order3 = new Order("Headphones", customer);

        // Map orders to customer (bi-directional mapping)
        customer.setOrders(Arrays.asList(order1, order2, order3));

        // Save customer (this will save orders as well because of CascadeType.ALL)
        customerRepository.save(customer);

        System.out.println("Customer saved with orders successfully!");

        System.out.println("\n--- All Orders In Database ---");
        orderRepository.findAll().forEach(o -> {
            System.out.println("Order ID: " + o.getId() + ", Product: " + o.getProductName() + ", Customer: "
                    + o.getCustomer().getName());
        });
    }
}
