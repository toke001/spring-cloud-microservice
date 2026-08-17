package com.javastart.bill.controller;

import com.javastart.bill.controller.dto.BillRequestDTO;
import com.javastart.bill.controller.dto.BillResponseDTO;
import com.javastart.bill.service.BillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
public class BillController {

    private final BillService billService;

    @Autowired
    public BillController(BillService billService) {
        this.billService = billService;
    }

    @GetMapping("/{billId}")
    public BillResponseDTO getBill(@PathVariable("billId") Long billId){
        return new BillResponseDTO(billService.getBillById(billId));
    }

    @PostMapping("/")
    public Long create(@RequestBody BillRequestDTO billRequestDTO){
        return billService.createBill(billRequestDTO.getAccountId(), billRequestDTO.getAmount(), billRequestDTO.getDefaultIs(),
                billRequestDTO.getOverDraftEnabled());
    }

    @PutMapping("/{billId}")
    public BillResponseDTO update(@PathVariable("billId") Long billId, @RequestBody BillRequestDTO billRequestDTO){
        return new BillResponseDTO(billService.update(billId, billRequestDTO.getAccountId(), billRequestDTO.getAmount(), billRequestDTO.getDefaultIs(),
                billRequestDTO.getOverDraftEnabled()));
    }

    @DeleteMapping("/{billId}")
    public BillResponseDTO delete(@PathVariable("billId") Long billId){
        return new BillResponseDTO(billService.delete(billId));
    }

    @GetMapping("/account/{accountId}")
    public List<BillResponseDTO> getBillsByAccountId(@PathVariable("accountId") Long accountId){
        return billService.getBillsByAccountId(accountId).stream()
                .map(BillResponseDTO::new)
                .collect(Collectors.toList());
    }
}
