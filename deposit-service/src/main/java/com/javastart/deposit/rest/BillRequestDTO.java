package com.javastart.deposit.rest;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Getter
@AllArgsConstructor
@NoArgsConstructor
@Setter
public class BillRequestDTO {

    private Long accountId;

    private BigDecimal amount;

    private Boolean defaultIs;

    private OffsetDateTime creationDate;

    private Boolean overDraftEnabled;
}
