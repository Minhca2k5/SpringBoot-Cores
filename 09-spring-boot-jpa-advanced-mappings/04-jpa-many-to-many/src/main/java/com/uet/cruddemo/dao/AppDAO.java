package com.uet.cruddemo.dao;

import com.uet.cruddemo.entity.Course;
import com.uet.cruddemo.entity.Instructor;
import com.uet.cruddemo.entity.InstructorDetail;
import com.uet.cruddemo.entity.Student;

import java.util.List;

public interface AppDAO {
    void save(Instructor theInstructor);
    Instructor findInstructorById(int theId);
    void deleteInstructorById(int theId);
    void save(InstructorDetail theInstructorDetail);
    InstructorDetail findInstructorDetailById(int theId);
    void deleteInstructorDetailById(int theId);
    List<Course> findCoursesByInstructorId(int theId);
    Instructor findInstructorByIdJoinFetch(int theId);
    void update(Instructor tempInstructor);
    void update(Course tempCourse);
    Course findCourseById(int theId);
    void deleteCourseById(int theId);
    void save(Course theCourse);
    Course findCourseAndReviewsByCourseId(int theId);
    Course findCourseAndStudentsByCourseId(int theId);
    Student findStudentAndCoursesByStudentId(int theId);
    void save(Student theStudent);
    Student findStudentById(int theId);
    void deleteStudentById(int theId);
}
