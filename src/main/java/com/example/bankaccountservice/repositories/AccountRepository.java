package com.example.bankaccountservice.repositories;

import com.example.bankaccountservice.entities.Account;
import com.example.bankaccountservice.enums.AccountType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;

import java.util.List;

@RepositoryRestResource
public interface AccountRepository extends JpaRepository<Account, String> {

    // GET /accounts/search/byType?t=CURRENT
    @RestResource(path = "/byType")
    List<Account> findByAccountType(@Param("t") AccountType type);
}
