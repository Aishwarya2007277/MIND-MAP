public class indexMarking {
    static void findRepeated(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            int index = Math.abs(arr[i]);
            if (arr[index - 1] < 0) {
                System.out.print(index + " ");
            } else {
                arr[index - 1] = -arr[index - 1];
            }
        }
    }
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 2, 5, 3};
        System.out.print("Repeated Numbers: ");
        findRepeated(arr);
    }
}
