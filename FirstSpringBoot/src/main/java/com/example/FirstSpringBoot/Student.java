package com.example.FirstSpringBoot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component

public class Student {
//    @Autowired
//    private Pen p;
//    public void exam(){
//        p.write();
//    }

//    @Autowired
//    private Pen p;
//
//    public void setP(Pen p) {
//        this.p = p;
//    }
//    public void exam(){
//        p.write();
//    }
//    @Autowired
//    private Writer w;
//    public void exam(){
//        w.exam();
//    }

    @Autowired
    private Writer w;

    public void setW(Writer w) {
        this.w = w;
    }
    public void exam(){
        w.exam();
    }

    // Constructor Injection
//    public Student(Writer w) {
//        this.w = w;
//        w.exam();// Assigning dependency to the current object
//    }

}
