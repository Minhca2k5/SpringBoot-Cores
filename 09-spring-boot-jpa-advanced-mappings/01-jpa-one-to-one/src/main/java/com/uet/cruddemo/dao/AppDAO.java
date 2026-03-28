package com.uet.cruddemo.dao;

import com.uet.cruddemo.entity.Instructor;
import com.uet.cruddemo.entity.InstructorDetail;

public interface AppDAO {
    void save(Instructor theInstructor);
    Instructor findInstructorById(int theId);
    void deleteInstructorById(int theId);
    void save(InstructorDetail theInstructorDetail);
    InstructorDetail findInstructorDetailById(int theId);
    void deleteInstructorDetailById(int theId);
}
