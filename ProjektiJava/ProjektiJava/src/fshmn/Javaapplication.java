package fshmn;
import java.util.Scanner;
public class Javaapplication {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);

        System.out.println("Shkruaj vleren fillestare: ");
        double vleraFillestare = in.nextDouble();

        System.out.println("Shkruaj normen (p.sh. 0.10): ");
        double norma = in.nextDouble();

        System.out.println("Shkruaj numrin e viteve: ");
        int vite = in.nextInt();

        
        for (int viti = 0; viti <= vite; viti= viti + 1) {
            double vlera = vleraFillestare * Math.pow(1 - norma, viti);
            System.out.println("Viti " + viti + ": " + vlera);
        }

        double vleraFinale = vleraFillestare * Math.pow(1 - norma, vite);
        System.out.println("\nShuma perfundimtare pas " + vite + " viteve: " + vleraFinale);
	}

}
