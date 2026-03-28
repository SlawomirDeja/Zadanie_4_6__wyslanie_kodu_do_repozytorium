package com.kodilla.zadanie_4_6__wyslanie_kodu_do_repozytorium;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Zadanie46WyslanieKoduDoRepozytoriumApplication {

    public static void main(String[] args) {
        SpringApplication.run(Zadanie46WyslanieKoduDoRepozytoriumApplication.class, args);

        Calculator calculator = new Calculator();
        System.out.println(calculator.add(5,5));
        System.out.println(calculator.subtract(7,5));
    }

}
