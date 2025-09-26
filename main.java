public class main {
    public static void main(String[] args) {
        int n = 6; // Size of the heart
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n * 2; j++) {
                if ((i == 0 && (j == 0 || j == n * 2 - 1)) || 
                    (i == 1 && (j < 2 || j > n * 2 - 3)) || 
                    (i == 2 && (j < 1 || j > n * 2 - 2)) || 
                    (i == 3 && (j < 2 || j > n * 2 - 3)) || 
                    (i > 3 && Math.abs(j - n) > i - 3)) {
                    System.out.print(" ");
                } else {
                    System.out.print("*");
                }
            }
            System.out.println();
        }
    }
}
