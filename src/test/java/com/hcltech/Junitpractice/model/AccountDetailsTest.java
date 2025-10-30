package com.hcltech.Junitpractice.model;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AccountDetailsTest {
    AccountDetails accountDetails=
            new AccountDetails("saiprasad",2345652345L,121,20000,"Savings");
    @BeforeEach
    public void getBalance(){
        System.out.println("balance amount"+accountDetails.getBalance());
        System.out.println("@BeforeEach block has been executed");
    }
    @Test
    public void validateName(){
        assertTrue(accountDetails.getName().matches("^[a-zA-Z]*$"));

    }
    @Test
    public void validAccountNumber() {
        String accountNumberStr = String.valueOf(accountDetails.getAccountNumber());
        assertTrue(accountNumberStr.matches("^\\d{10}$"));
    }
    @Test
    public void CustomerIdTest(){
        assertTrue(accountDetails.getCutomerId()>=0);
    }
    @Test
    public void BalanceTest(){
        assertTrue(accountDetails.getBalance()>=0);
    }
    @Test
    public void AccountTypeTest() {
        String type = accountDetails.getAccountType();
        assertTrue(type.matches("Savings|Current|Fixed"), "Account type should be Savings, Current, or Fixed");
    }
    @Test
    public void depositTest(){
        accountDetails.deposit(677);
        System.out.println("depost test has been executed");
        assertEquals(20677,accountDetails.getBalance());
    }
    @Test
    public void withdrawTest(){
        accountDetails.withdraw(799);
        System.out.println("withdraw block has executed");

    }
    @AfterEach
    public void balance(){
        System.out.println("balance amount "+accountDetails.getBalance());
    }


}
