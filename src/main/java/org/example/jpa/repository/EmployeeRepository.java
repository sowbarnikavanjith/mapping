package org.example.jpa.repository;

import org.example.jpa.ENTITY.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee,Long> {
    //derivedquery methods
    Optional<Employee> findByName(String Name);


    //using nativesql
    @Query(
            value="Select * from Employee Where email=:email ",nativeQuery = true
    )
    Optional<Employee> findByEmail(@Param("email")String email);
}
