import java.util.Scanner;

public class Main {

    static void sortowanieBabelkowe(int[] tablica) {
        for (int i = 0; i < tablica.length - 1; i++) {
            for (int j = 0; j < tablica.length - 1 - i; j++) {
                if (tablica[j] < tablica[j + 1]) {
                    int temp = tablica[j];
                    tablica[j] = tablica[j + 1];
                    tablica[j + 1] = temp;
                }
            }
        }
    }

    static void wyswietlTablice(int[] tablica) {
        for (int i = 0; i < tablica.length; i++) {
            System.out.print(tablica[i] + " ");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] tablica = new int[10];

        for (int i = 0; i < tablica.length; i++) {
            System.out.print("Podaj liczbe " + (i + 1) + ": ");
            tablica[i] = scanner.nextInt();
        }

        sortowanieBabelkowe(tablica);

        System.out.println("Tablica posortowana malejaco:");
        wyswietlTablice(tablica);

        scanner.close();
    }
}
