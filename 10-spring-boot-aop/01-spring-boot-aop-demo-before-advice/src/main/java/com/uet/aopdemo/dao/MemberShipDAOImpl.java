package com.uet.aopdemo.dao;

import org.springframework.stereotype.Repository;

import java.lang.reflect.Member;

@Repository
public class MemberShipDAOImpl implements MembershipDAO{

    @Override
    public void addMembership() {
        System.out.println(getClass() + ": Doing my DB work: Adding a membership");
    }

    @Override
    public String getMember() {
        return "MemberShipDAOImpl Member";
    }
}
