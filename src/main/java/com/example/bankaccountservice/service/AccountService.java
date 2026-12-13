package com.example.bankaccountservice.service;

import com.example.bankaccountservice.dto.AccountRequestDTO;
import com.example.bankaccountservice.dto.AccountResponseDTO;

import java.util.List;

public interface AccountService {

    List<AccountResponseDTO> getAccounts();

    AccountResponseDTO getAccount(String id);

    AccountResponseDTO addAccount(AccountRequestDTO accountRequestDTO);

    AccountResponseDTO updateAccount(String id, AccountRequestDTO accountRequestDTO);

    Boolean deleteAccount(String id);
}
