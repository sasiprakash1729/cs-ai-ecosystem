package com.infosys.encapsulation;

public class BankAccount {

    private String accountHolderName;
    private String accountNumber;
    private String ifscCode;
    private Long balance;

    public BankAccount(String accountHolderName, String accountNumber, String ifscCode) {
        this.accountHolderName = accountHolderName;
        this.accountNumber = accountNumber;
        this.ifscCode = ifscCode;
        this.balance = 0L;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public Long getBalance() {
        return balance;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public String getIfscCode() {
        return ifscCode;
    }
}
