package com.kemalkeskin.customer_service.repository;

import com.kemalkeskin.customer_service.model.Customer;
import jakarta.persistence.EntityManager;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class HibernateCustomerImp implements ICustomerDal{

    @Autowired
    private EntityManager entityManager;



    @Override
    public List<Customer> listCustomers() {
        Session session=entityManager.unwrap(Session.class);
        return session.createQuery("FROM Customer",Customer.class).getResultList();

    }

    @Override
    public Customer getById(int id) {
        Session session=entityManager.unwrap(Session.class);
        return session.find(Customer.class,id);
    }

    @Override
    public Optional<Customer> findById(int id) {
        Session session=entityManager.unwrap(Session.class);
        Customer customer= session.find(Customer.class,id);
        return Optional.of(customer);
    }

    @Override
    public void addCustomer(Customer customer) {

        Session session=entityManager.unwrap(Session.class);
        session.merge(customer);

    }

    @Override
    public void updateCustomer(Customer customer) {
        entityManager.merge(customer);
    }

    @Override
    public void deleteById(int id) {
        Session session=entityManager.unwrap(Session.class);
        Customer customer=session.find(Customer.class,id);
        session.remove(customer);

    }

    @Override
    public boolean existsByNationalId(String nationalId) {

        Session session=entityManager.unwrap(Session.class);
       List<Customer> customer=session.createQuery("FROM Customer c WHERE c.nationalId = :nationalId", Customer.class)
                .setParameter("nationalId",nationalId).getResultList();
        return !customer.isEmpty();

    }

    @Override
    public boolean existsByPhoneNumbers(String phoneNumbers) {
        Session session=entityManager.unwrap(Session.class);
        List<Customer> customer=session.createQuery("FROM Customer c WHERE c.phoneNumbers = :phoneNumbers", Customer.class)
                .setParameter("phoneNumbers",phoneNumbers).getResultList();
        return !customer.isEmpty();
    }

    public  boolean existsByNationalIdAndDifferentId(String nationalId, int id) {
        String jpql = "SELECT COUNT(c) FROM Customer c WHERE c.nationalId = :nationalId AND c.id <> :id";
        Long count = entityManager.createQuery(jpql, Long.class)
                .setParameter("nationalId", nationalId)
                .setParameter("id", id)
                .getSingleResult();
        return count > 0;
    }

    public boolean existsByPhoneNumbersAndDifferentId(String phoneNumbers, int id) {
        String jpql = "SELECT COUNT(c) FROM Customer c WHERE c.phoneNumbers = :phoneNumbers AND c.id <> :id";
        Long count = entityManager.createQuery(jpql, Long.class)
                .setParameter("phoneNumbers", phoneNumbers)
                .setParameter("id", id)
                .getSingleResult();
        return count > 0;
    }
}
