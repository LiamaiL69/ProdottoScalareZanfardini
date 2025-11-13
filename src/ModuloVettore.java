import java.util.concurrent.Callable;

public class ModuloVettore implements Callable<Double> {
    private int[] V;

    public ModuloVettore(int[] V) {
        this.V = V;
    }

    @Override
    public Double call() {
        double somma = 0;
        for (int val : V) {
            somma += val * val;
        }
        return Math.sqrt(somma);
    }
}
