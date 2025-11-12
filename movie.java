import java.util.Scanner;

public class movie {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        int[] lengths = new int[n];
        for (int i = 0; i < n; i++) {
            lengths[i] = scanner.nextInt();
        }

        int[] ratings = new int[n];
        for (int i = 0; i < n; i++) {
            ratings[i] = scanner.nextInt();
        }

        int bestIndex = 0;
        int maxProduct = lengths[0] * ratings[0];
        int maxRating = ratings[0];


        for (int i = 1; i < n; i++) {
            int currentProduct = lengths[i] * ratings[i];

    
            if (currentProduct > maxProduct || 
               (currentProduct == maxProduct && i < bestIndex)) {
                
                bestIndex = i;
                maxProduct = currentProduct;
                maxRating = ratings[i];
            }
        }

        System.out.println(bestIndex + 1);

        scanner.close();
    }
}