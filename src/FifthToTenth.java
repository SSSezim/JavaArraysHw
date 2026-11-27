import java.util.Scanner;
public class FifthToTenth {
    void main() {
        Scanner sc = new Scanner(System.in);

        //5TASK(Calculate a shopping total)-----------------------------------------------
        int[] array = new int[5];
        int total = 0;
        double average = 0;

        for(int i = 0; i < array.length; i++){
            System.out.print((i+1) + ")Enter a price: ");
            array[i] = sc.nextInt();
            total += array[i];
            average = (double) total/(i+1);
        }
        System.out.println("Total will be: " + total);
        System.out.println("Average: " + average);

        //6TASK(Find the number of passing scores)-----------------------------------------------
        int[] arr = new int[6];
        int count = 0;

        for(int i = 0; i < arr.length; i++){
            System.out.println((i+1) + ")Enter your score(0-100): ");
            arr[i] = sc.nextInt();
            if(arr[i] >= 60){
                count++;
            }
        }
        System.out.println("Scores: ");
        for(int n: arr) System.out.print( n + " ");
        System.out.println("\nPassed: " + count);

        //7TASK(Create a doubled array)-----------------------------------------------

        int[] ar = {2, 6, 4, 10, 5, 7};
        int[] doubled = new int[ar.length];

        for(int i = 0; i < ar.length; i++){
            doubled[i] = ar[i] * 2;
        }

        System.out.println("Original: ");
        for(int n : ar) System.out.print(n + " ");

        System.out.println("\nDoubled: ");
        for(int n : doubled) System.out.print(n + " ");
        System.out.println();

        //8TASK(Check two arrays position by position)-----------------------------------------------

        int[] arr1 = {1, 6, 9, 4, 3, 7};
        int[] arr2 = {8, 2, 9, 5, 1, 7};
        int count1 = 0;

        for(int i = 0; i<arr1.length; i++){
            if(arr1[i] == arr2[i] ){
                count1++;
            }
        }
        System.out.println("First array: ");
        for(int n : arr1) System.out.print(n + " ");

        System.out.println("\nSecond array: ");
        for (int n : arr2) System.out.print(n + " ");

        System.out.println("\nCount: " + count1);

        //9TASK(Sum each row of a matrix)-----------------------------------------------
        int[][] mtrx = {
                {20, 1, 50},
                {87, 21, 5},
                {90, 87, 2}
        };
        for(int i = 0; i < mtrx.length; i++){
            int rowSum = 0;
            for(int j = 0; j <mtrx[i].length; j++){
                rowSum += mtrx[i][j];
            }
            System.out.println("Row " + (i + 1) + ": " + rowSum);

        }

        //10TASK(Find the maximum in each row)-----------------------------------------------

        int[][] matrix = {
                {101, 99, 1, 95},
                {34, 29, 43, 39},
                {55, 67, 78, 70}

        };
        for (int i = 0; i < matrix.length; i++) {
            int max = matrix[i][0];
            for (int j = 1; j < matrix[i].length; j++) {
                if (matrix[i][j] > max) {
                    max = matrix[i][j];
                }
            }

            System.out.println("Row " + (i + 1) + ": max = " + max);
        }


        sc.close();
    }
}
