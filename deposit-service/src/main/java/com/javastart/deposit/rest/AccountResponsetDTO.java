package com.javastart.deposit.rest;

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

}
