import java.util.Arrays;

public class InsertionSortPosition {
    
    // Method to perform insertion sort and find positions
    public static int[] findInsertionSortPositions(int[] A) {
        int N = A.length;
        int[] positions = new int[N];
        
        // Create a copy of the original array to sort
        int[] sortedArray = Arrays.copyOf(A, N);
        
        // Perform insertion sort on the copied array
        for (int i = 1; i < N; i++) {
            int key = sortedArray[i];
            int j = i - 1;

            // Move elements of sortedArray[0..i-1], that are greater than key,
            // to one position ahead of their current position
            while (j >= 0 && sortedArray[j] > key) {
                sortedArray[j + 1] = sortedArray[j];
                j = j - 1;
            }
            sortedArray[j + 1] = key;
        }

        // Create a mapping of the original values to their sorted positions
        for (int i = 0; i < N; i++) {
            // Find the position of A[i] in the sorted array
            for (int j = 0; j < N; j++) {
                if (A[i] == sortedArray[j]) {
                    positions[i] = j;
                    break;
                }
            }
        }
        
        return positions;
    }

    public static void main(String[] args) {
        int[] A = {5, 3, 8, 6, 2};
        
        int[] positions = findInsertionSortPositions(A);
        
        System.out.println("Original Array: " + Arrays.toString(A));
        System.out.println("Positions in Sorted Array: " + Arrays.toString(positions));
    }
}
