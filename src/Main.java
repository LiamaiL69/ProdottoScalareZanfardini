import java.util.concurrent.*;
import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        System.out.print("Inserisci la dimensione dei vettori: ");
        int n = sc.nextInt();
        sc.nextLine();

        int[] U = new int[n];
        int[] V = new int[n];


        System.out.println("Inserisci gli elementi del vettore U:");
        for (int i = 0; i < n; i++) {
            System.out.print("U[" + i + "] = ");
            U[i] = sc.nextInt();
            sc.nextLine();
        }

        System.out.println("Inserisci gli elementi del vettore V:");
        for (int i = 0; i < n; i++) {
            System.out.print("V[" + i + "] = ");
            V[i] = sc.nextInt();
            sc.nextLine();
        }


        ExecutorService executor = Executors.newFixedThreadPool(3);


        Future<Integer> futuroProdotto = executor.submit(new ProdottoScalare(U, V));
        Future<Double> futuroModuloU = executor.submit(new ModuloVettore(U));
        Future<Double> futuroModuloV = executor.submit(new ModuloVettore(V));

        try {

            int prodotto = futuroProdotto.get();
            double moduloU = futuroModuloU.get();
            double moduloV = futuroModuloV.get();


            double cosAlfa = prodotto / (moduloU * moduloV);
            double angoloRad = Math.acos(cosAlfa);
            double angoloDeg = Math.toDegrees(angoloRad);

            System.out.println("\n--- RISULTATI ---");
            System.out.println("Prodotto scalare U·V = " + prodotto);
            System.out.println("|U| = " + moduloU);
            System.out.println("|V| = " + moduloV);
            System.out.println("cos(α) = " + cosAlfa);
            System.out.println("Angolo α = " + angoloDeg + "°");

        } catch (InterruptedException | ExecutionException e) {
            System.out.println("Errore: " + e.getMessage());;
        }
    }
}
