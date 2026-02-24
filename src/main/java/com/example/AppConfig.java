package com.example;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    static {
        IO.println("----loading configuration------");
    }
    public AppConfig() {
        IO.println("I am 0 arg constructor");
    }

    @Bean
    public Vehicle car(){
        IO.println("I am Car");
        return new Car();
    }
    @Bean
    public Vehicle cycle(){
        IO.println("I am Cycle");
        return new Cycle();
    }
    @Bean
    public Vehicle bike(){
        IO.println("I am Bike");
        return new Bike();
    }
    @Bean
    public TravelAgent travelAgent(){
        return new TravelAgent(bike());
    }
}
