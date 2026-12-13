package com.example.bankaccountservice.api;

import com.example.bankaccountservice.dto.AccountRequestDTO;
import com.example.bankaccountservice.dto.AccountResponseDTO;
import com.example.bankaccountservice.service.AccountService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@AllArgsConstructor
@RequestMapping("/api/bankAccounts")
public class AccountApi {

    private final AccountService accountService;

    @GetMapping
    public List<AccountResponseDTO> getAccounts() {
        return accountService.getAccounts();
    }

    @GetMapping("/{id}")
    public AccountResponseDTO getAccount(@PathVariable String id) {
        return accountService.getAccount(id);
    }

    @PostMapping
    public AccountResponseDTO save(@RequestBody AccountRequestDTO accountRequestDTO) {
        return accountService.addAccount(accountRequestDTO);
    }

    @PutMapping("/{id}")
    public AccountResponseDTO update(@PathVariable String id, @RequestBody AccountRequestDTO accountRequestDTO) {
        return accountService.updateAccount(id, accountRequestDTO);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        accountService.deleteAccount(id);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, String>> handleException(RuntimeException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage()));
    }
}
