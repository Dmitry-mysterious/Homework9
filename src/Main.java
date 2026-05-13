void main() {
    // Задача 1
    System.out.println("--|| Задача 1 ||--");

    int[] inputArray1 = {45400, 52250, 43600, 59830, 47600};
    float[] outputArray1 = new float[4];

    int sum = 0;
    int max = -1;
    int min = inputArray1[0];
    float average;

    for (int array1 : inputArray1) {
        sum += array1;
        outputArray1[0] = sum;

        if (array1 > max) {
            max = array1;
            outputArray1[1] = max;
        }

        if (array1 < min) {
            min = array1;
            outputArray1[2] = min;
        }

        average = (float) sum / inputArray1.length;
        outputArray1[3] = average;
    }

    System.out.println(Arrays.toString(inputArray1));
    System.out.println(Arrays.toString(outputArray1));

    System.out.println();


    // Задача 2
    System.out.println("--|| Задача 2 ||--");

    int[] inputArray2 = {70500, 60250, 63600, 80830, 77600};
    float[] outputArray2 = new float[inputArray2.length];

    int indexArray2 = 0;

    for (float array2 : inputArray2) {
        outputArray2[indexArray2] =  array2 -  array2 * 0.13f;
        indexArray2++;
    }

    System.out.println(Arrays.toString(inputArray2));
    System.out.println(Arrays.toString(outputArray2));

    System.out.println();


    // Задача 3
    System.out.println("--|| Задача 3 ||--");

    int[] inputArray3 = {4200, 7200, 4900, 5000, 6500};
    boolean[] outputArray3 = new boolean[inputArray3.length];

    int indexArray3 = 0;

    for (int array3 : inputArray3) {
        outputArray3[indexArray3] = array3 > 5000;
        indexArray3++;
    }

    System.out.println(Arrays.toString(inputArray3));
    System.out.println(Arrays.toString(outputArray3));

    System.out.println();


    // Задача 4
    System.out.println("--|| Задача 4 ||--");

    int[] inputArray4 = {6000, 5000, -1000, 3000, -2000};
    boolean[] outputArray4 = new boolean[1];

    for (int array4 : inputArray4) {
        if (array4 < 0) {
            outputArray4[0] = false;
            break;
        } else {
            outputArray4[0] = true;
        }
    }

    System.out.println(Arrays.toString(inputArray4));
    System.out.println(Arrays.toString(outputArray4));

    System.out.println();


    // Задача 5
    System.out.println("--|| Задача 5 ||--");

    int[] inputArray5 = {1_200_000, 1_250_000, 980_300, 1_500_500, 0};
    int[] outputArray5 = new int[1];

    int countRentableMonth = 0;

    for (int array5 : inputArray5) {
        if (array5 > 0) {
            countRentableMonth++;
            outputArray5[0] = countRentableMonth;
        }
    }

    System.out.println(Arrays.toString(inputArray5));
    System.out.println(Arrays.toString(outputArray5));
}
