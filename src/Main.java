//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Arrays;

class FinanceTasks {
    public static void main(String[] args) {
        // Задача 1
        int[] inputArray1 = {12000, 8500, 10000, 9500, 11000};
        float[] outputArray1 = new float[4]; // [сумма, макс, мин, среднее]
        int sum = 0, max = inputArray1[0], min = inputArray1[0];
        for (int payment : inputArray1) {
            sum += payment;
            if (payment > max) max = payment;
            if (payment < min) min = payment;
        }
        float avg = (float) sum / inputArray1.length;
        outputArray1[0] = sum;
        outputArray1[1] = max;
        outputArray1[2] = min;
        outputArray1[3] = avg;
        System.out.println("inputArray1: " + Arrays.toString(inputArray1));
        System.out.println("outputArray1: " + Arrays.toString(outputArray1));

        // Задача 2
        int[] inputArray2 = {30000, 40000, 25000, 60000, 50000};
        float[] outputArray2 = new float[inputArray2.length];
        int idx2 = 0;
        for (int salary : inputArray2) {
            outputArray2[idx2++] = salary * 0.13f;
        }
        System.out.println("inputArray2: " + Arrays.toString(inputArray2));
        System.out.println("outputArray2: " + Arrays.toString(outputArray2));

        // Задача 3
        int[] inputArray3 = {4500, 5200, 6000, 3000, 7000};
        boolean[] outputArray3 = new boolean[inputArray3.length];
        int idx3 = 0;
        for (int bonus : inputArray3) {
            outputArray3[idx3++] = bonus > 5000;
        }
        System.out.println("inputArray3: " + Arrays.toString(inputArray3));
        System.out.println("outputArray3: " + Arrays.toString(outputArray3));

        // Задача 4
        int[] inputArray4 = {1500, 1200, 1000, 800, 500};
        boolean outputArray4 = true;
        for (int balance : inputArray4) {
            if (balance < 0) {
                outputArray4 = false;
                break;
            }
        }
        System.out.println("inputArray4: " + Arrays.toString(inputArray4));
        System.out.println("outputArray4: " + outputArray4);

        // Задача 5
        int[] inputArray5 = {10000, -5000, 3000, 0, 7000};
        int outputArray5 = 0;
        for (int profit : inputArray5) {
            if (profit > 0) outputArray5++;
        }
        System.out.println("inputArray5: " + Arrays.toString(inputArray5));
        System.out.println("outputArray5: " + outputArray5);
    }
}