package com.hcltech.Junitpractice.model;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AccountDetails {
    private String name;
    private Long accountNumber;
    private int cutomerId;
    private double balance;
    private String accountType;

    public void deposit( double depositAmount){
        balance =  balance+depositAmount;
    }
    public boolean withdraw(double withdrawAmount){
        if (withdrawAmount > balance){
            System.out.println("Insufficient Funds");
            return false;
        }else{
            balance=balance-withdrawAmount;
            return true;
        }
    }

    @Override
    public String toString() {
        return "AccountDetails{" +
                "name='" + name + '\'' +
                ", accountNumber=" + accountNumber +
                ", cutomerId=" + cutomerId +
                ", balance=" + balance +
                ", accountType='" + accountType + '\'' +
                '}';
    }
}
