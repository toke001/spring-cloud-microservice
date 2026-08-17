package com.javastart.account.controller.dto;

import lombok.Data;

import java.time.OffsetDateTime;
import java.util.List;

@Data
public class AccountRequestDTO {

    private String name;

    private String email;

    private String phone;

    private OffsetDateTime creationDate;

    private List<Long> bills;
}
