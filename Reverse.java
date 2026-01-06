class ReverseArray {
    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};

        int n = arr.length;

        for (int i = 0; i < n / 2; i++) {
            int temp = arr[i];
            arr[i] = arr[n - 1 - i];
            arr[n - 1 - i] = temp;
        }

        // Print reversed array
        for (int value : arr) {
            System.out.print(value + " ");
        }
    }
}
