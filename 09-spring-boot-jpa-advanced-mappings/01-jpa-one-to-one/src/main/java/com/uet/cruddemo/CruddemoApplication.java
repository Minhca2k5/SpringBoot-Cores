package com.uet.cruddemo;

import com.uet.cruddemo.dao.AppDAO;
import com.uet.cruddemo.entity.Instructor;
import com.uet.cruddemo.entity.InstructorDetail;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CruddemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(CruddemoApplication.class, args);
	}

    @Bean
    public CommandLineRunner commandLineRunner(AppDAO appDAO) {
        return runner -> {
//           createInstructor(appDAO);
//           findInstructor(appDAO);
//           deleteInstructor(appDAO);
//            createInstructorDetail(appDAO);
//            findInstructorDetail(appDAO);
//            deleteInstructorDetail(appDAO);
        };
    }

    private void createInstructorDetail(AppDAO appDAO) {
        Instructor tempInstructor =
                new Instructor("Tuan", "Pham", "tuan@gmail.com");

        InstructorDetail tempInstructorDetail =
                new InstructorDetail("http://www.youtube.com/tuanpham", "Playing Games");

        tempInstructor.setInstructorDetail(tempInstructorDetail);
        tempInstructorDetail.setInstructor(tempInstructor);
        System.out.println("Saving instructor detail: " + tempInstructorDetail);
        appDAO.save(tempInstructorDetail);
    }

    private void deleteInstructorDetail(AppDAO appDAO) {
        int theId = 2;
        System.out.println("Deleting instructor detail id: " + theId);
        appDAO.deleteInstructorDetailById(theId);
        System.out.println("Done!");
    }

    private void findInstructorDetail(AppDAO appDAO) {
        int theId = 1;
        InstructorDetail tempInstructorDetail = appDAO.findInstructorDetailById(theId);
        System.out.println("Found instructor detail: " + tempInstructorDetail);
        System.out.println("The associated instructor: " + tempInstructorDetail.getInstructor());
    }

    private void deleteInstructor(AppDAO appDAO) {
        int theId = 1;
        System.out.println("Deleting instructor id: " + theId);
        appDAO.deleteInstructorById(theId);
    }

    private void findInstructor(AppDAO appDAO) {
        int theId = 1;
        Instructor tempInstructor = appDAO.findInstructorById(theId);
        System.out.println("Found instructor: " + tempInstructor);
    }

    private void createInstructor(AppDAO appDAO) {
        Instructor tempInstructor =
                new Instructor("Chien", "Nguyen", "chien@gmail.com");

        InstructorDetail tempInstructorDetail =
                new InstructorDetail("http://www.youtube.com/chiennguyen", "Guitar");

        tempInstructor.setInstructorDetail(tempInstructorDetail);
        System.out.println("Saving instructor: " + tempInstructor);
        appDAO.save(tempInstructor);
    }

}
