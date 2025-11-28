package com.eazybyter.authserver.config;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Employee {
    private int age;
    private int experience;
    private String name;


    public Employee(int age, int experience, String name) {
        this.age = age;
        this.experience = experience;
        this.name = name;
    }


    @Override
    public String toString() {
        return name + " (Age: " + age + ", Exp: " + experience + ")";
    }
}
