import java.util.Scanner;

void main() {

    //1TASK(Sum of numbers at odd indices)-----------------------------------------------
    int[] array = {2,4,6,8,1,3,5,7};
    int sum = 0;

    for(int i = 0; i < array.length; i++){
        if(i % 2 != 0) {
            sum += array[i];
        }
    }
    System.out.println("Sum at odd indices: " + sum);

    //2TASK(Count multiples of 3)-----------------------------------------------

    Scanner sc = new Scanner(System.in);

    int[] arr = new int[10];
    int count = 0;

    for(int i = 0; i < arr.length; i++){
        System.out.println((i+1) + ")Enter a number: " );
        arr[i] = sc.nextInt();
        if(arr[i] % 3 == 0){
            count++;
        }
    }
    for(int n : arr){
        System.out.print(n + " ");
    }

    System.out.println("\nCount of values divisible by 3 : " + count);

    //3TASK(Find the first matching value)-----------------------------------------------

    int[] ar = {2, 4, 8, 3, 9, 4, 5, 0};
    boolean found = false;

    System.out.println("Enter a number: ");
    int num = sc.nextInt();

    for(int i = 0; i < ar.length; i++){
        if(ar[i] == num){
            System.out.println("This number was found at index: " + i);
            found = true;
            break;
        }
    }
    if(!found){
        System.out.println("Not found");
    }

    //4TASK(Replace values above a limit)-----------------------------------------------

    int[] arr1 = {23, 43, 11, 56, 32, 99, 7};
    System.out.print("Limit: ");
    int limit = sc.nextInt();

    System.out.println("Original array: ");
    for(int n : arr1) System.out.print(n + " ");

    for(int i = 0; i < arr1.length; i++){
        if(limit < arr1[i]){
            arr1[i] = limit;
        }
    }

    System.out.println("\nChanged: ");
    for(int n : arr1) System.out.print(n + " ");

    sc.close();
}
