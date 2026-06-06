package pl.kurs.java.spaceexpress.app;

import java.util.Objects;

public class StringPoolDiagnostic {
    public static void main(String[] args) {
        String token1 = "GALAXY-EXP";
        String token2 = "GALAXY" + "-EXP";

        String part1 = "GALAXY";
        String token3 = part1 + "-EXP";
        String token4 = new String("GALAXY-EXP");
        String token5 = token4.intern();

        // Odpowiedz na pytania (TAK/NIE + uzasadnienie dlaczego):
        System.out.println("Czy token1 == token2? " + (token1 == token2));
        // Tak - konkatenacja na poziomie compile - wskazujemy na ten sam obiekt.
        System.out.println("Czy token1 == token3? " + (token1 == token3));
        // Nie - token3 w runtime powstaje nowy obiekt z powodu zmiennej part1
        System.out.println("Czy token1 == token4? " + (token1 == token4));
        // Nie - użycie new String wymusza stworzenie nowego obiektu String
        System.out.println("Czy token1 == token5? " + (token1 == token5));
        // Tak - metoda intern zwraca referencje do Stringa który jest już w StringPool
        System.out.println("Jak bezpiecznie porównać wartości token4 i token1, zabezpieczając się przed null? Zapisz kod.");
        System.out.println(token1.equals(token4));

        // Dwa sposoby na zabezpiecznie się przed null
        // 1:
        System.out.println("GALAXY-EXP".equals(token4)); // użycie literału który nigdy nie jest null
        // 2:
        System.out.println(Objects.equals(token1, token4));
        // Metoda equals z Objects zawsze sprawdza czy a jest nullem
    }
}
