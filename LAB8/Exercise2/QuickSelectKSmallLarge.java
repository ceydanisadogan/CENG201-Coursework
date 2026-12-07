import java.util.Scanner;

public class QuickSelectKSmallLarge {

    // Partition the array around the last element (pivot).
    public static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;

                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        // Place the pivot in its correct sorted position.
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }

    // Find the element at targetIndex as if the array were sorted.
    public static int quickSelect(int[] arr, int low,
                                  int high, int targetIndex) {
        while (low <= high) {
            int pivotIndex = partition(arr, low, high);

            if (pivotIndex == targetIndex) {
                return arr[pivotIndex];
            } else if (targetIndex < pivotIndex) {
                high = pivotIndex - 1;
            } else {
                low = pivotIndex + 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = input.nextInt();

        if (n <= 0) {
            System.out.println("The number of elements must be positive.");
            input.close();
            return;
        }

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = input.nextInt();
        }

        System.out.print("Enter k: ");
        int k = input.nextInt();

        if (k < 1 || k > n) {
            System.out.println("Invalid value of k!");
        } else {
            // Convert k to zero-based target indexes.
            int smallestIndex = k - 1;
            int largestIndex = n - k;

            // Use separate copies because Quickselect modifies the array.
            int[] smallestArray = arr.clone();
            int[] largestArray = arr.clone();

            int kthSmallest = quickSelect(
                    smallestArray, 0, n - 1, smallestIndex);

            int kthLargest = quickSelect(
                    largestArray, 0, n - 1, largestIndex);

            System.out.println("Kth smallest element: " + kthSmallest);
            System.out.println("Kth largest element: " + kthLargest);
        }

        input.close();
    }
}
