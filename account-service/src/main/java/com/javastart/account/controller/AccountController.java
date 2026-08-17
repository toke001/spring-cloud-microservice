package com.javastart.account.controller;

import com.javastart.account.controller.dto.AccountRequestDTO;
import com.javastart.account.controller.dto.AccountResponsetDTO;
import com.javastart.account.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class AccountController {

    private final AccountService accountService;

    @Autowired
    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping("/{accountId}")
    public AccountResponsetDTO getAccount(@PathVariable("accountId") Long accountId){
        return new AccountResponsetDTO(accountService.getAccountById(accountId));
    }

    @PostMapping("/")
    public Long create(@RequestBody AccountRequestDTO accountRequestDTO){
        return accountService.createAccount(accountRequestDTO.getName(), accountRequestDTO.getEmail(),
                accountRequestDTO.getPhone(), accountRequestDTO.getBills());
    }

    @PutMapping("/{accountId}")
    public AccountResponsetDTO update(@PathVariable("accountId") Long accountId,
            @RequestBody AccountRequestDTO accountRequestDTO){
        return new AccountResponsetDTO(accountService.updateAccount(accountId, accountRequestDTO.getName(), accountRequestDTO.getEmail(),
                accountRequestDTO.getPhone(), accountRequestDTO.getBills()));
    }

    @DeleteMapping("/{accountId}")
    public AccountResponsetDTO delete(@PathVariable("accountId") Long accountId){
        return new AccountResponsetDTO(accountService.delete(accountId));
    }
}
