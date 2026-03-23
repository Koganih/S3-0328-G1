package main;

import models.Persona;

import java.time.LocalDate;
import java.time.Period;

public class Main {
    public static void main(String[] args) {
        LocalDate hoy = LocalDate.now();
        Persona Sara = new Persona("Sarah", "Ruiz",
                LocalDate.of(2007, 8, 22), false);

       System.out.println("Nombre: " + Sara.getNombres());

       int edad = Period.between(Sara.getFechaNacimiento(), hoy).getYears();
        System.out.println(Sara.getNombres() + " tiene " + edad + " años.");
    }
}
