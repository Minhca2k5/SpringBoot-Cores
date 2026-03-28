package com.uet.aopdemo;

import com.uet.aopdemo.dao.AccountDAO;
import com.uet.aopdemo.dao.MembershipDAO;
import com.uet.aopdemo.service.TrafficFortuneService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class AopdemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(AopdemoApplication.class, args);
	}

    @Bean
    public CommandLineRunner commandLineRunner(AccountDAO TheAccountDAO,
                                               MembershipDAO TheMembershipDAO,
                                               TrafficFortuneService theTrafficFortuneService) {
        return runner -> {
//            demoTheBeforeAdvice(TheAccountDAO, TheMembershipDAO);
//            demoTheAfterReturningAdvice(TheAccountDAO);
//            demoTheAfterThrowingAdvice(TheAccountDAO);
//            demoTheAfterAdvice(TheAccountDAO);
//            demoTheAroundAdvice(theTrafficFortuneService);
//            demoTheAroundAdviceHandleException(theTrafficFortuneService);
            demoTheAroundAdviceRethrowException(theTrafficFortuneService);
        };
    }

    private void demoTheAroundAdviceRethrowException(TrafficFortuneService theTrafficFortuneService) {
        System.out.println("\nMain Program: demoTheAroundAdvice");
        System.out.println("Calling getFortune()");
        try {
            boolean tripWire = true;
            String data = theTrafficFortuneService.getFortune(tripWire);
            System.out.println("\nMy fortune is: " + data);
        } catch (Exception e) {
            System.out.println("\n\nMain Program ... caught exception: " + e);
        }
        System.out.println("Finished");
    }

    private void demoTheAroundAdviceHandleException(TrafficFortuneService theTrafficFortuneService) {
        System.out.println("\nMain Program: demoTheAroundAdvice");
        System.out.println("Calling getFortune()");
        boolean tripWire = true;
        String data = theTrafficFortuneService.getFortune(tripWire);
        System.out.println("\nMy fortune is: " + data);
        System.out.println("Finished");
    }

    private void demoTheAroundAdvice(TrafficFortuneService theTrafficFortuneService) {
        System.out.println("\nMain Program: demoTheAroundAdvice");
        System.out.println("Calling getFortune()");
        String data = theTrafficFortuneService.getFortune();
        System.out.println("\nMy fortune is: " + data);
        System.out.println("Finished");
    }

    private void demoTheAfterAdvice(AccountDAO theAccountDAO) {
        List<Account> theAccounts = null;
        try {
            // add a boolean flag to simulate exceptions
            boolean tripWire = false;
            theAccounts = theAccountDAO.findAccounts(tripWire);
        } catch (Exception e) {
            System.out.println("\n\nMain Program ... caught exception: " + e);
        }
        System.out.println("theAccounts: " + theAccounts);
    }

    private void demoTheAfterThrowingAdvice(AccountDAO theAccountDAO) {
        List<Account> theAccounts = null;
        try {
            // add a boolean flag to simulate exceptions
            boolean tripWire = true;
            theAccounts = theAccountDAO.findAccounts(tripWire);
        } catch (Exception e) {
            System.out.println("\n\nMain Program ... caught exception: " + e);
        }
        System.out.println("theAccounts: " + theAccounts);
    }

    private void demoTheAfterReturningAdvice(AccountDAO theAccountDAO) {
        List<Account> theAccounts = theAccountDAO.findAccounts();
        System.out.println("theAccounts: " + theAccounts);
    }

    private void demoTheBeforeAdvice(AccountDAO theAccountDAO, MembershipDAO theMembershipDAO) {
        Account theAccount = new Account();
        theAccount.setName("Minh");
        theAccount.setLevel("Platinum");
        theAccountDAO.addAccount(theAccount);
        System.out.println(theAccountDAO.doWork());
        theAccountDAO.setName("foobar");
        theAccountDAO.setServiceCode("silver");
        String name = theAccountDAO.getName();
        String serviceCode = theAccountDAO.getServiceCode();
        theMembershipDAO.addMembership();
        System.out.println(theMembershipDAO.getMember());
    }

}
