public class findFrequencyModulo {
    static void findFrequency(int[] arr, int n) {
        for (int i = 0; i < n; i++) {
            int index = (arr[i] - 1) % n;
            arr[index] += n;
        }
        for (int i = 0; i < n; i++) {
            System.out.println((i + 1) + " -> " + (arr[i] / n));
        }
    }
    public static void main(String[] args) {
        int[] arr = {2, 3, 3, 2, 5};
        findFrequency(arr, arr.length);
    }
}