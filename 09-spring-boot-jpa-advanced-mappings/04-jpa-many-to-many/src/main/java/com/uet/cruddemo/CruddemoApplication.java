package com.uet.cruddemo;

import com.uet.cruddemo.dao.AppDAO;
import com.uet.cruddemo.entity.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class CruddemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(CruddemoApplication.class, args);
	}

    @Bean
    public CommandLineRunner commandLineRunner(AppDAO appDAO) {
        return runner -> {
//            createCourseAndStudents(appDAO);
//            findCourseAndStudents(appDAO);
//            findStudentAndCourses(appDAO);
//            addCoureseForStudents(appDAO);
//            deleteCourse(appDAO);
            deleteStudent(appDAO);
        };
    }

    private void deleteStudent(AppDAO appDAO) {
        int theId = 1;
        System.out.println("Deleting student id: " + theId);
        appDAO.deleteStudentById(theId);
        System.out.println("Done!");
    }

    private void addCoureseForStudents(AppDAO appDAO) {
        List<Integer> studentIds = new ArrayList<>();
        studentIds.add(1);
        studentIds.add(2);
        studentIds.add(3);
        List<Course> newCourses = new ArrayList<>();
        newCourses.add(new Course("Rubik's Cube - How to Speed Cube"));
        newCourses.add(new Course("Atari 2600 - Game Development"));
        newCourses.add(new Course("The Ultimate Guide to Game Development with Unity 2020"));
        for (int i = 0; i < studentIds.size(); i++) {
            int studentId = studentIds.get(i);
            System.out.println("Add courses for student id: " + studentId);
            Student tempStudent = appDAO.findStudentAndCoursesByStudentId(studentId);
            System.out.println("Loaded student: " + tempStudent);
            System.out.println("Old Courses: " + tempStudent.getCourses());
            tempStudent.addCourse(newCourses.get(i));
            appDAO.save(tempStudent);
            System.out.println("New Courses: " + tempStudent.getCourses());
            System.out.println("Done!");
        }

    }

    private void findStudentAndCourses(AppDAO appDAO) {
        int theId = 2;
        System.out.println("Finding student id: " + theId);
        Student tempStudent = appDAO.findStudentAndCoursesByStudentId(theId);
        System.out.println("Student: " + tempStudent);
        System.out.println("Courses: " + tempStudent.getCourses());
        System.out.println("Done!");
    }

    private void findCourseAndStudents(AppDAO appDAO) {
        int theId = 10;
        System.out.println("Finding course id: " + theId);
        Course tempCourse = appDAO.findCourseAndStudentsByCourseId(theId);
        System.out.println("Course: " + tempCourse);
        System.out.println("Students: " + tempCourse.getStudents());
        System.out.println("Done!");
    }

    private void createCourseAndStudents(AppDAO appDAO) {
        Course tempCourse = new Course("Pacman - How To Score One Million Points");
        tempCourse.addStudent(new Student("Minh", "Phan", "minh@gmail.com"));
        tempCourse.addStudent(new Student("Thuc", "Le", "thuc@gmail.com"));
        tempCourse.addStudent(new Student("Huy", "Thieu", "huy@gmail.com"));
        System.out.println("Saving the course: " + tempCourse);
        System.out.println("With students: " + tempCourse.getStudents());
        appDAO.save(tempCourse);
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
        int theId = 11;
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
