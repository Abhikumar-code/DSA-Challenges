import java.util.*;

class array {
    public static void printarr(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static int[] oddarr(int[] arr) {
        int oddcount = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 != 0) {
                oddcount++;
            }
        }

        int[] result = new int[oddcount];
        int index = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 != 0) {
                result[index] = arr[i];
                index++;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array");
        int n = sc.nextInt();
        int[] myarr = new int[n];
        System.out.println("Enter the elements of the array");
        for (int i = 0; i < n; i++) {
            myarr[i] = sc.nextInt();
        }
        // int[] myarr= { 4, 5, 56, 2 ,3,9,11};
        //Customise array
        System.out.println("Our old array");
        printarr(myarr);
        int[] result = oddarr(myarr);
        System.out.println("Our new array");
        printarr(result);

    }
}