package com.fahami.cda;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");

        // Méthode classique de manipulation de deux ArrayList
        List<String> cities = new ArrayList<>();
        cities.add("Paris");
        cities.add("Lyon");
        cities.add("Marseille");
        cities.add("Grenoble");

        List<String> citiesUpper = new ArrayList<>();
        for (String city : cities) {
            citiesUpper.add(city.toUpperCase());
        }
        IO.println(citiesUpper);

        // Manipulation de liste avec les streams
        List<String> citiesUpperFunctionnal = cities.stream()
            .map(city -> city.toUpperCase()) // transformer chaque élement en majuscule
            .collect(Collectors.toList()); // La collection obtenue à rendre en List

        IO.println(citiesUpperFunctionnal);


        // Gérer les exceptions 
        Functional sum = (a,b) -> a + b;
        Functional multiply = (a,b) -> a * b;
        Functional divide = (a, b) -> a/b;

        IO.println("Somme : " + sum.operation(4,5));
        IO.println("Mutiplication : " + multiply.operation(4,5));
        IO.println("Mutiplication : " + divide.operation(4,5));

    }

    @FunctionalInterface
    public interface  Functional {
        int operation(int a, int b);
    }
}