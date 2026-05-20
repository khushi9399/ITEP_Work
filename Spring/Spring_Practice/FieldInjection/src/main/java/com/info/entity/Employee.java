package com.info.entity;

import org.springframework.stereotype.Component;

@Component
public class Employee {
    private int id = 101;
    private String name = "Khushi";

    public String toString() {
        return id + " " + name;
    }
}
