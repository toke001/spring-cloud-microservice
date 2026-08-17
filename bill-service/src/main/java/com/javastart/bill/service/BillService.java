package com.javastart.bill.service;

import com.javastart.bill.entity.Bill;
import com.javastart.bill.exception.BillNotFoundException;
import com.javastart.bill.repository.BillRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;

@Service
public class BillService {

    private final BillRepository billRepository;

    public BillService(BillRepository billRepository) {
        this.billRepository = billRepository;
    }

    public Bill getBillById(Long billId){
        return billRepository.findById(billId).orElseThrow(() -> new BillNotFoundException("Unable to find bill with id: " + billId));
    }

    public Long createBill(Long accountId, BigDecimal amount, Boolean defaultIs, Boolean overDraftEnabled)
    {
        Bill bill = new Bill(accountId, amount, defaultIs, OffsetDateTime.now(), overDraftEnabled);
        return billRepository.save(bill).getBillId();
    }

    public Bill update(Long billId, Long accountId, BigDecimal amount, Boolean defaultIs, Boolean overDraftEnabled){
        Bill bill = new Bill(accountId, amount, defaultIs, overDraftEnabled);
        bill.setBillId(billId);
        return billRepository.save(bill);
    }

    public Bill delete(Long billId){
        Bill billById = getBillById(billId);
        billRepository.deleteById(billId);
        return billById;
    }

    public List<Bill> getBillsByAccountId(Long accountId){
        return billRepository.getBillsByAccountId(accountId);
    }
}
