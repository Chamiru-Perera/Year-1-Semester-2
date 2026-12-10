public class InsertionSortD {
    public static void insertionSortD(int[] A) {
    
        for (int j = 1; j < A.length; j++) {
            
            int key = A[j];

            int i = j - 1;

            while (i >= 0 && A[i] < key) {
                A[i + 1] = A[i];
                i = i - 1;
            }

            A[i + 1] = key;
        }
    }

    public static void main(String[] args) {
        int[] A = {4, 2, 10, 1, 5, 6};

        System.out.print("Array before sorting:");
        for (int i = 0; i < A.length; i++) {
            System.out.print(A[i] + " ");
        }
          System.out.println();
        insertionSortD(A);
     
        System.out.print("Array in descending order:");
        for (int i = 0; i < A.length; i++) {
            System.out.print(A[i] + " ");
        }
    }
}