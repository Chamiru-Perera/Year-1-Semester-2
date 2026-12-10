public class InsertionSortShifts {
    public static void main(String[] args) {
        int[] arr = {20, 13, 2, 4, 6}; 
        int shifts = 0; 

        System.out.print("Given array: ");
        printArray(arr);

        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j = j - 1;
                shifts++; 
            }
            arr[j + 1] = key;
        }

        System.out.print("Sorted array: ");
        printArray(arr);

        System.out.println("Number of shifts: " + shifts);
    }

    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println(); 
    }
}