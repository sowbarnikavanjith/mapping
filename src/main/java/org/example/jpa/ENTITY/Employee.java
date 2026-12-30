package org.example.jpa.ENTITY;

import jakarta.persistence.*;
//import org.example.jpa.address;
import org.example.jpa.status;

@Entity
@Table(name="emptable")
public class Employee {
    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private Long id;
    @Column
    private String name;
    @Column
    private String email;
    @Column
    private Integer age;
    @Column
    private Double salary;
    @Column
    private String phoneNumber;
    @Column
    private String password;
//    @Enumerated(EnumType.STRING)
//    private status checkstatus;
//    @Embedded
//    private address adres;
    public Employee(){

    }

    public Employee(Long id, String name, String email, Integer age, Double salary, String phoneNumber, String password) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.age = age;
        this.salary = salary;
        this.phoneNumber = phoneNumber;
        this.password = password;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
