package com.uet.aopdemo.dao;

import com.uet.aopdemo.Account;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AccountDAOImpl implements AccountDAO{

    private String name;
    private String serviceCode;

    @Override
    public void addAccount(Account theAccount) {
        System.out.println(getClass() + ": Doing my DB work: Adding an account");
    }

    @Override
    public boolean doWork() {
        return false;
    }

    public String getName() {
        System.out.println(getClass() + ": in getName()");
        return name;
    }

    public void setName(String name) {
        System.out.println(getClass() + ": in setName()");
        this.name = name;
    }

    public String getServiceCode() {
        System.out.println(getClass() + ": in getServiceCode()");
        return serviceCode;
    }

    public void setServiceCode(String serviceCode) {
        System.out.println(getClass() + ": in setServiceCode()");
        this.serviceCode = serviceCode;
    }

    @Override
    public List<Account> findAccounts() {
        return findAccounts(false);
    }

    @Override
    public List<Account> findAccounts(boolean tripWire) {

        // simulate an exception
        if (tripWire) {
            throw new RuntimeException("No soup for you!!!");
        }

        return List.of(
                new Account("John", "Silver"),
                new Account("Madhu", "Platinum"),
                new Account("Luca", "Gold")
        );
    }
}
