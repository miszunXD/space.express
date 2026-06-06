package pl.kurs.java.spaceexpress.app;

import pl.kurs.java.spaceexpress.model.SpaceCourier;

public class MemoryChallenge {
    public static void main(String[] args) {
        SpaceCourier courier = new SpaceCourier("Jan", "Kowalski", 3, "ID-991", true);
        optimizeRoute(courier);
        System.out.println(courier.getRating()); // Co tu się wypisze i dlaczego?
        // Wypisze się 3 z oryginalnego obiektu. Do metody optimizeRoute przekazujemy kopie adresu referencji
        // Tworzy sie nowy obiekt na stercie z nowym ratingiem, ale w Main wywołujemy referencje na oryginalny
        // obiekt co zwraca na pierwotne 3.
    }

    public static void optimizeRoute(SpaceCourier c) {
        c = SpaceCourier.builder()
                .firstName(c.getFirstName())
                .lastName(c.getLastName())
                .rating(5)
                .employeeId(c.getEmployeeId())
                .active(c.isActive())
                .build();
    }
}

/*
GC - pytania
1. Metadane o klasach, polach trafiają do Metaspace.
Obiekty tworzone przez new/Builder trafiają do Young Generation
2. Zjawisko to nazywa się memory leak(wyciek pamięci). Mamy statyczną listę która na poziomie klasy
utrzymuje referencje do obiektów zawartych w liście. Klasa i pola statyczne uznawane są za osiągalne przez
GarbageCollector Root, dlatego pomimo braku realnego korzystania z listy i jje obiektów, obiekty te nadal
będą znajdować się w pamięci. Rozwiżaniem w tej sytaucji byłoby wyczyszczenie listy "manualnie".
 */