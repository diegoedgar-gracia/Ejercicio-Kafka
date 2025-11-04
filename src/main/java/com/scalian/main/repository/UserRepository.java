package com.scalian.main.repository;

import com.scalian.main.domain.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

     List<User> findByCountry(String country);

     User findByDni(String dni);
}
