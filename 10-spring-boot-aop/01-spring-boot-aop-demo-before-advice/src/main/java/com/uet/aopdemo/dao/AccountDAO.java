package com.uet.aopdemo.dao;

import com.uet.aopdemo.Account;

public interface AccountDAO {
    void addAccount(Account theAccount);
    boolean doWork();
}
