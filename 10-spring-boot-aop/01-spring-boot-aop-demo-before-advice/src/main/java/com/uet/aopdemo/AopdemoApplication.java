package com.uet.aopdemo;

import com.uet.aopdemo.dao.AccountDAO;
import com.uet.aopdemo.dao.MembershipDAO;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class AopdemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(AopdemoApplication.class, args);
	}

    @Bean
    public CommandLineRunner commandLineRunner(AccountDAO TheAccountDAO, MembershipDAO TheMembershipDAO) {
        return runner -> {
            demoTheBeforeAdvice(TheAccountDAO, TheMembershipDAO);
        };
    }

    private void demoTheBeforeAdvice(AccountDAO theAccountDAO, MembershipDAO theMembershipDAO) {
        Account theAccount = new Account();
        theAccountDAO.addAccount(theAccount);
        System.out.println(theAccountDAO.doWork());
        System.out.println("\n");
        theMembershipDAO.addMembership();
        System.out.println(theMembershipDAO.getMember());
    }

}
