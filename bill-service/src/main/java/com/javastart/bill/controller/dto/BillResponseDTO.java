package com.javastart.bill.controller.dto;

import com.javastart.bill.entity.Bill;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@AllArgsConstructor
@Getter
public class BillResponseDTO {

    private Long billId;

    private Long accountId;

    private BigDecimal amount;

    private Boolean defaultIs;

    private OffsetDateTime creationDate;

    private Boolean overDraftEnabled;

    public BillResponseDTO(Bill bill) {
        billId = bill.getBillId();
        accountId = bill.getAccountId();
        amount = bill.getAmount();
        defaultIs = bill.getDefaultIs();
        creationDate = bill.getCreationDate();
        overDraftEnabled = bill.getOverDraftEnabled();
    }
}
