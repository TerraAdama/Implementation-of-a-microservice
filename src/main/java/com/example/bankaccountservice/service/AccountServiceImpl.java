package com.example.bankaccountservice.service;

import com.example.bankaccountservice.dto.AccountRequestDTO;
import com.example.bankaccountservice.dto.AccountResponseDTO;
import com.example.bankaccountservice.entities.Account;
import com.example.bankaccountservice.mapper.AccountMapper;
import com.example.bankaccountservice.repositories.AccountRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
@Transactional
@AllArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;

    private final AccountMapper mapper;

    @Override
    public List<AccountResponseDTO> getAccounts() {
        return mapper.toDtos(accountRepository.findAll());
    }

    @Override
    public AccountResponseDTO getAccount(String id) {
        return mapper.toDto(findAccount(id));
    }

    @Override
    public AccountResponseDTO addAccount(AccountRequestDTO accountRequestDTO) {
        Account account = Account.builder()
                .id(UUID.randomUUID().toString())
                .createdAt(new Date())
                .accountType(accountRequestDTO.getAccountType())
                .balance(accountRequestDTO.getBalance())
                .currency(accountRequestDTO.getCurrency())
                .build();
        Account savedAccount = accountRepository.save(account);
        return mapper.toDto(savedAccount);
    }

    @Override
    public AccountResponseDTO updateAccount(String id, AccountRequestDTO accountRequestDTO) {
        // On garde l'id, la date de création et le client ; on ne modifie que les champs fournis
        Account account = findAccount(id);
        if (accountRequestDTO.getBalance() != null) account.setBalance(accountRequestDTO.getBalance());
        if (accountRequestDTO.getCurrency() != null) account.setCurrency(accountRequestDTO.getCurrency());
        if (accountRequestDTO.getAccountType() != null) account.setAccountType(accountRequestDTO.getAccountType());
        Account savedAccount = accountRepository.save(account);
        return mapper.toDto(savedAccount);
    }

    @Override
    public Boolean deleteAccount(String id) {
        Account account = findAccount(id);
        accountRepository.delete(account);
        return true;
    }

    private Account findAccount(String id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(String.format("Account %s not found", id)));
    }
}
