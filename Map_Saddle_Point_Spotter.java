import java.util.Scanner;
public class Map_Saddle_Point_Spotter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] arr = new int[3][3];
        System.out.println("Enter 3x3 grid:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        boolean found = false;
        for (int i = 0; i < 3; i++) {
            int minCol = 0;
            for (int j = 1; j < 3; j++) {
                if (arr[i][j] < arr[i][minCol]) {
                    minCol = j;
                }
            }
            boolean isMax = true;
            for (int k = 0; k < 3; k++) {
                if (arr[k][minCol] > arr[i][minCol]) {
                    isMax = false;
                    break;
                }
            }
            if (isMax) {
                System.out.println("Saddle Point: " + arr[i][minCol]
                        + " at (Row " + (i + 1)
                        + ", Col " + (minCol + 1) + ")");
                found = true;
            }
        }
        if (!found) {
            System.out.println("No Saddle Point Found");
        }
    }
}