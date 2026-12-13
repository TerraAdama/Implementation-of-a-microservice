package com.example.bankaccountservice;

import com.example.bankaccountservice.entities.Account;
import com.example.bankaccountservice.entities.Customer;
import com.example.bankaccountservice.enums.AccountType;
import com.example.bankaccountservice.repositories.AccountRepository;
import com.example.bankaccountservice.repositories.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@SpringBootApplication
public class BankAccountServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(BankAccountServiceApplication.class, args);
    }

    // Jeu de données de test au démarrage
    @Bean
    CommandLineRunner start(AccountRepository accountRepository, CustomerRepository customerRepository) {
        return args -> {
            List.of("Mohamed", "Yassine", "Hanae", "Imane").forEach(name ->
                    customerRepository.save(Customer.builder().name(name).build()));

            customerRepository.findAll().forEach(customer -> {
                for (int i = 0; i < 10; i++) {
                    Account account = Account.builder()
                            .id(UUID.randomUUID().toString())
                            .accountType(Math.random() > 0.5 ? AccountType.CURRENT : AccountType.SAVING)
                            .balance(10000 + Math.random() * 90000)
                            .createdAt(new Date())
                            .currency("MAD")
                            .customer(customer)
                            .build();
                    accountRepository.save(account);
                }
            });
        };
    }
}
