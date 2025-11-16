package com.fahami.cda;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");

        // CREATION DES VARIABLES
        // Méthode classique de manipulation de deux ArrayList
        List<String> cities = new ArrayList<>();
        cities.add("Paris");
        cities.add("Lyon");
        cities.add("Marseille");
        cities.add("Grenoble");

        // Création de listes à taille fixe de nombres
        List<Integer> numbers = List.of(1, 2, 23, 8, 20, 20,  10);

        // Création de listes à taille fixe de fruits
        List<String> fruits = List.of("mangue", "fraise", "banane", "framboise");
        fruits.forEach(IO::println); // similaire à fruits.forEach(f -> IO.println(f));
     
        // CREATION ET MANIPULATION DES STREAMS
        // Compter le nombre de villes appelées "Lyon" dans la liste des villes
        long numberLyonCities = cities.stream()
                            .filter(c -> c.equals("Lyon"))
                            .count();

        IO.println("nombre de villes appellées Lyon : " + numberLyonCities);


        // Compter le nombre de fois où 2 apparaît
        long repetitivesNumbersOfTwo = numbers.stream()
                                .filter(v -> v == 2)
                                .count();

        IO.println("nombre de 2 : " + repetitivesNumbersOfTwo);
        
        // Afficher les nombres de manière ordonnée à l'aide  de la programmation fonctionnelle
        IO.println("La liste des nombres : ");
        numbers.stream() // pas besoin de transformer la collection en stream pour utiliser une boucle forEach
        .forEachOrdered(s -> IO.println(s)); // on peut utiliser forEeach sans importance d'ordre

        // Transformer chaque ville en majuscule
        List<String> citiesUpper = cities.stream()
                                    .map(c -> c.toUpperCase())
                                    .collect(Collectors.toList()); // changer le type de sortie de la collection de données
        citiesUpper.forEach(c -> IO.println(c)); // Afficher chaque ville en majsucule
        
        // Filtrer les nombres supérieurs à 3 et les afficher
        List<Integer> numberSuperiorToThree = numbers.stream()
                                            .filter( i -> i >3)
                                            .distinct() // permet d'exclure les nombres doublons et n'obtenir que des valeurs uniques
                                            .sorted((e1, e2) -> e2 - e1) // par défaut les valeurs sont triées par ordre ascendant
                                            .collect(Collectors.toList());

        IO.println("Les nombres supérieurs à 3 : ");
        numberSuperiorToThree.forEach(IO::println);


        // L'utilisation de méthodes terminales
        List<String> fruitsUppercase = fruits.stream()
                                    .map(String::toUpperCase)
                                    .collect(Collectors.toList()); // collect est une méthode terminale

        

        // IO.println(fruitsUppercase.getClass().getName());
        fruitsUppercase.forEach(f -> IO.println(f));
        Optional sum = numbers.stream()
                .distinct() // récuperer uniquement les valeurs uniques 
                .reduce((e1, e2) -> e1 + e2); // faire la somme des valeurs uniques trouvées
        IO.println(sum);
    }
}