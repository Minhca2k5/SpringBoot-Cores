package com.uet.cruddemo.dao;

import com.uet.cruddemo.entity.Instructor;
import com.uet.cruddemo.entity.InstructorDetail;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public class AppDAOImpl implements AppDAO{

    private EntityManager entityManager;

    public AppDAOImpl(EntityManager theEntityManager) {
        entityManager = theEntityManager;
    }
    @Override
    @Transactional
    public void save(Instructor theInstructor) {
        entityManager.persist(theInstructor);
    }

    @Override
    public Instructor findInstructorById(int theId) {
        return entityManager.find(Instructor.class, theId);
    }

    @Override
    @Transactional
    public void deleteInstructorById(int theId) {
        entityManager.remove(findInstructorById(theId));
    }

    @Override
    @Transactional
    public void save(InstructorDetail theInstructorDetail) {
        entityManager.persist(theInstructorDetail);
    }

    @Override
    public InstructorDetail findInstructorDetailById(int theId) {
        return entityManager.find(InstructorDetail.class, theId);
    }

    @Override
    @Transactional
    public void deleteInstructorDetailById(int theId) {
        InstructorDetail tempInstructorDetail = findInstructorDetailById(theId);
        if(tempInstructorDetail.getInstructor()!=null){
            tempInstructorDetail.getInstructor().setInstructorDetail(null);
        }
        entityManager.remove(tempInstructorDetail);
    }
}
