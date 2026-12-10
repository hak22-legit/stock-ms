package kh.edu.istad.restfulapi.repository;

import kh.edu.istad.restfulapi.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.UUID;

public interface CustomerRepository extends JpaRepository <Customer, UUID> {



}
