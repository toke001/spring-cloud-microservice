package com.javastart.bill.exception;

public class BillNotFoundException extends RuntimeException{

    public BillNotFoundException(String s) {
        super(s);
    }
}
