package com.example.bankaccountservice.entities;

import com.example.bankaccountservice.enums.AccountType;
import org.springframework.data.rest.core.config.Projection;

// Utilisation : GET /accounts?projection=p1
@Projection(types = Account.class, name = "p1")
public interface AccountProjection {
    String getId();
    AccountType getAccountType();
    Double getBalance();
}
