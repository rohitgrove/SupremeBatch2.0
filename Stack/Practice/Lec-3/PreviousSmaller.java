import java.util.Stack;

public class PreviousSmaller {
    public static int[] previousSmaller(int arr[]) {
        int ans[] = new int[arr.length];
        Stack<Integer> st = new Stack<>();
        for (int i = arr.length - 1; i >= 0; i--) {
            while (!st.isEmpty() && arr[i] < arr[st.peek()]) {
                ans[st.pop()] = arr[i];
            }

            st.push(i);
        }

        while (!st.isEmpty()) {
            ans[st.pop()] = -1;
        }

        return ans;
    }

    public static void printArr(int arr[]) {
        for (int ele : arr) {
            System.out.print(ele + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int arr1[] = { 2, 1, 4, 6, 3 };
        System.out.println("Before: ");
        printArr(arr1);
        System.out.println("After: ");
        printArr(previousSmaller(arr1));
        int arr2[] = { 8, 4, 6, 2, 3 };
        System.out.println("Before: ");
        printArr(arr2);
        System.out.println("After: ");
        printArr(previousSmaller(arr2));
    }
}
