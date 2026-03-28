package com.uet.cruddemo.dao;

import com.uet.cruddemo.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public class StudentDAOImpl implements StudentDAO{

    // define field for entity manager
    private EntityManager entityManager;

    // inject entity manager using constructor injection
    @Autowired
    public StudentDAOImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    // implement save method

    @Override
    @Transactional
    public void save(Student theStudent) {
        entityManager.persist(theStudent); // persist method is used to save an entity
    }

    @Override
    public Student findById(Integer id) {
        return entityManager.find(Student.class, id); // find method is used to retrieve an entity by its primary key
    }

    @Override
    public List<Student> findAll() {
        // create query
        TypedQuery<Student> query = entityManager.createQuery("from Student order by lastName", Student.class);

        // return query results
        return query.getResultList();
    }

    @Override
    public List<Student> findByLastName(String lastName) {
        // create query
        TypedQuery<Student> query = entityManager.createQuery(
                "from Student where lastName = :theData", Student.class);

        // set query parameter
        query.setParameter("theData", lastName);

        // return query results
        return query.getResultList();
    }

    @Override
    @Transactional
    public void update(Student theStudent) {
        entityManager.merge(theStudent); // merge is used to update an existing entity
    }

    @Override
    @Transactional
    public void deleteById(Integer id) {
        // retrieve the student
        Student student = findById(id);
        // delete student
        entityManager.remove(student);
    }

    @Override
    @Transactional
    public int deleteAll() {
        return entityManager.createQuery("delete from Student").executeUpdate(); // return number of rows deleted
    }
}
