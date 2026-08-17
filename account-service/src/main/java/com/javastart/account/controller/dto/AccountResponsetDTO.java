package com.javastart.account.controller.dto;

import com.javastart.account.entity.Account;
import lombok.Data;

import java.time.OffsetDateTime;
import java.util.List;

@Data
public class AccountResponsetDTO {

    private Long accountId;

    private String name;

    private String email;

    private String phone;

    private OffsetDateTime creationDate;

    private List<Long> bills;

    public AccountResponsetDTO(Account account) {
        accountId = account.getAccountId();
        name = account.getName();
        email = account.getEmail();
        phone = account.getPhone();
        creationDate = account.getCreationDate();
        bills = account.getBills();
    }
}
