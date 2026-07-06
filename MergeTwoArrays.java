import java.util.Scanner;

//BT gop mang 1 va mang 2 thanh mang 3
public class MergeTwoArrays {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("- Nhap mang 1 (ngan cach nhau boi dau phay(,)): ");
        String[] arr1 = input.nextLine().split(",");

        System.out.print("Mang 1: [ ");
        for (int i = 0; i < arr1.length; i++) {
            System.out.print(arr1[i]);
            if (i < arr1.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println(" ]");

        System.out.print("- Nhap mang 2 (ngan cach nhau boi dau phay(,)): ");
        String[] arr2 = input.nextLine().split(",");

        System.out.print("Mang 2: [ ");
        for (int i = 0; i < arr2.length; i++) {
            System.out.print(arr2[i]);
            if (i < arr2.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.print(" ]");

        String[] arr3 = new String[arr1.length + arr2.length];
        for (int i = 0; i < arr1.length; i++) {
            arr3[i] = arr1[i];
        }

        for (int i = 0; i < arr2.length; i++) {
            arr3[arr1.length + i] = arr2[i];
        }

        System.out.println();
        System.out.print("=> Mang 3 sau khi gop: [ ");
        for (int i = 0; i < arr3.length; i++) {
            System.out.print(arr3[i]);
            if (i < arr3.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.print(" ]");
        input.close();

    }
}
