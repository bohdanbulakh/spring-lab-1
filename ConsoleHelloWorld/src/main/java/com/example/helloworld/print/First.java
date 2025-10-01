package com.example.helloworld.print;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(1)
public class First implements Print{
    @Override
    public void print() {
        System.out.println("First");

    }
}
