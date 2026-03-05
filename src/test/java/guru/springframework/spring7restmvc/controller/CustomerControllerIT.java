package guru.springframework.spring7restmvc.controller;

import guru.springframework.spring7restmvc.entities.Customer;
import guru.springframework.spring7restmvc.model.CustomerDTO;
import guru.springframework.spring7restmvc.repositories.CustomerRepository;
import guru.springframework.spring7restmvc.services.CustomerServiceJPA;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class CustomerControllerIT {

    @Autowired
    CustomerController customerController;

    @Autowired
    CustomerRepository customerRepository;

    @Test
    void testGetList() {

        List<CustomerDTO> customerDTOS = customerController.listAllCustomers();

        assertThat(customerDTOS.size()).isEqualTo(3);
    }

    @Test
    void testGetById() {

        Customer customer = customerRepository.findAll().getFirst();

        CustomerDTO customer2 = customerController.getCustomerById(customer.getId());

        assertThat(customer2).isNotNull();
        assertThat(customer2.getId()).isEqualTo(customer.getId());
    }

    @Test
    void testGetByIdNotFound() {
        assertThrows(NotFoundException.class,
                () -> customerController.getCustomerById(UUID.randomUUID()));

    }
}