package com.scalian.main;

import org.springframework.boot.SpringApplication;

public class TestCursoTestingApplication {

    public static void main(String[] args) {
        SpringApplication.from(CursoTestingApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
