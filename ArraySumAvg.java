public class ArraySumAvg{
    public static void main(String[] args) {
        int[] numbers = new int[5];
        numbers = new int[]{10, 20, 30, 40, 50};
        int sum = 0;
        for (int i = 0; i <numbers.length; i++){
            sum = sum + numbers[i];
        }
        double average = (double) sum/numbers.length;
        System.out.println("Sum of the array elements: " + sum);
        System.out.println("Average of the array elements: " + average);
    }
}
