package com.uet.cruddemo;

import com.uet.cruddemo.dao.AppDAO;
import com.uet.cruddemo.entity.Course;
import com.uet.cruddemo.entity.Instructor;
import com.uet.cruddemo.entity.InstructorDetail;
import com.uet.cruddemo.entity.Review;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class CruddemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(CruddemoApplication.class, args);
	}

    @Bean
    public CommandLineRunner commandLineRunner(AppDAO appDAO) {
        return runner -> {
//            createCourseAndReviews(appDAO);
//            retrieveCourseAndReviews(appDAO);
            deleteCourseandReviews(appDAO);
        };
    }

    private void deleteCourseandReviews(AppDAO appDAO) {
        int theId = 10;
        System.out.println("Deleting course id: " + theId);
        appDAO.deleteCourseById(theId);
        System.out.println("Done!");
    }

    private void retrieveCourseAndReviews(AppDAO appDAO) {
        int theId = 10;
        System.out.println("Finding course id: " + theId);
        Course tempCourse = appDAO.findCourseAndReviewsByCourseId(theId);
        System.out.println("Course: " + tempCourse);
        System.out.println("Reviews: " + tempCourse.getReviews());
        System.out.println("Done!");
    }

    private void createCourseAndReviews(AppDAO appDAO) {
        Course tempCourse = new Course("Pacman - How To Score One Million Points");

        tempCourse.addReview(new Review("Great course ... loved it!"));
        tempCourse.addReview(new Review("Cool course, job well done"));
        tempCourse.addReview(new Review("What a dumb course, you are an idiot!"));

        System.out.println("Saving the course: " + tempCourse);
        System.out.println("With reviews: " + tempCourse.getReviews());

        appDAO.save(tempCourse);

        System.out.println("Done!");
    }

    private void deleteCourse(AppDAO appDAO) {
        int theId = 10;
        System.out.println("Deleting course id: " + theId);
        appDAO.deleteCourseById(theId);
        System.out.println("Done!");
    }

    private void updateCourse(AppDAO appDAO) {
        int theId = 10;
        System.out.println("Finding course id: " + theId);
        Course tempCourse = appDAO.findCourseById(theId);
        System.out.println("Updating course id: " + theId);
        tempCourse.setTitle("Updated course title");
        appDAO.update(tempCourse);
        System.out.println("Done!");
    }

    private void updateInstructor(AppDAO appDAO) {
        int theId = 1;
        System.out.println("Finding instructor id: " + theId);
        Instructor tempInstructor = appDAO.findInstructorById(theId);
        System.out.println("Updating instructor id: " + theId);
        tempInstructor.setLastName("Huy");
        appDAO.update(tempInstructor);
        System.out.println("Done!");
    }

    private void findInstructorWithCourseJoinFetch(AppDAO appDAO) {
        int theId = 1;
        System.out.println("Finding instructor id: " + theId);
        Instructor tempInstructor = appDAO.findInstructorByIdJoinFetch(theId);
        System.out.println("Instructor: " + tempInstructor);
        System.out.println("Courses: " + tempInstructor.getCourses());
        System.out.println("Done!");
    }

    private void findCoursesForInstructor(AppDAO appDAO) {
        int theId = 1;
        System.out.println("Finding instructor id: " + theId);
        Instructor tempInstructor = appDAO.findInstructorById(theId);
        System.out.println("Instructor: " + tempInstructor);
        List<Course> theCourses = appDAO.findCoursesByInstructorId(theId);
        tempInstructor.setCourses(theCourses);
        System.out.println("Courses: " + tempInstructor.getCourses());
        System.out.println("Done!");
    }

    private void findInstructorWithCourses(AppDAO appDAO) {
        int theId = 1;
        System.out.println("Finding instructor id: " + theId);
        Instructor tempInstructor = appDAO.findInstructorById(theId);
        System.out.println("Instructor: " + tempInstructor);
        System.out.println("Courses: " + tempInstructor.getCourses());
        System.out.println("Done!");
    }

    private void createInstructorWithCourses(AppDAO appDAO) {
        Instructor tempInstructor =
                new Instructor("Thuc", "Le", "thuc@gmail.com");

        InstructorDetail tempInstructorDetail =
                new InstructorDetail("http://www.youtube.com/thucle", "piano");

        tempInstructor.setInstructorDetail(tempInstructorDetail);
        Course tempCourse1 = new Course("Guitar course");
        Course tempCourse2 = new Course("Piano course");
        tempInstructor.add(tempCourse1);
        tempInstructor.add(tempCourse2);
        System.out.println("Saving instructor: " + tempInstructor);
        System.out.println("Courses: " + tempInstructor.getCourses());
        appDAO.save(tempInstructor);
        System.out.println("Done!");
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
        System.out.println("Done!");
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
