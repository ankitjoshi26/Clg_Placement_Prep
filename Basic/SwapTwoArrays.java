public class SwapTwoArrays {
    public static void main(String[] args) {

        int[] arr1 = {1, 2, 3, 4};
        int[] arr2 = {5, 6, 7, 8};

        for (int i = 0; i < arr1.length; i++) {
            int temp = arr1[i];
            arr1[i] = arr2[i];
            arr2[i] = temp;
        }

        System.out.print("Array 1: ");
        for (int x : arr1)
            System.out.print(x + " ");

        System.out.print("\nArray 2: ");
        for (int x : arr2)
            System.out.print(x + " ");
    }
}