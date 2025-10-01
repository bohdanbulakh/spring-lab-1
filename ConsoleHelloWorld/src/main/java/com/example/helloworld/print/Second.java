package com.example.helloworld.print;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(2)
public class Second implements Print {
    @Override
    public void print() {
        System.out.println("Second");
    }
}
