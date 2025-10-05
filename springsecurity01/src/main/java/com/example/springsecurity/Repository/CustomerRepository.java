package com.example.springsecurity.Repository;

import com.example.springsecurity.Entity.RegisterCustomerEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerRepository extends CrudRepository<RegisterCustomerEntity,Long> {

    Optional<RegisterCustomerEntity> findByName(String name);
}
