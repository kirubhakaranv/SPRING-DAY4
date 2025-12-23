package com.example.FirstSpringBoot;

import org.springframework.stereotype.Component;

@Component
public class Pencil implements Writer{
    @Override
    public void exam() {
        System.out.println("Writing using pencil");
    }
}
