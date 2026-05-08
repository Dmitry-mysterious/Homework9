void main() {
    // Задача 1
    System.out.println("--|| Задача 1 ||--");

    int[] inputArray1 = {45400, 52250, 43600, 59830, 47600};
    int[] outputArray1 = new int[4];

    int sum = 0;
    int max = -1;
    int min = 1_000_000;
    int average;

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

        average = sum / inputArray1.length;
        outputArray1[3] = average;
    }

    System.out.println(Arrays.toString(inputArray1));
    System.out.println(Arrays.toString(outputArray1));

    System.out.println();


    // Задача 2
    System.out.println("--|| Задача 2 ||--");

    int[] inputArray2 = {70500, 60250, 63600, 80830, 77600};
    float[] outputArray2 = new float[5];

    int i = 0;

    for (float array2 : inputArray2) {
        outputArray2[i] =  array2 -  array2 * 0.13f;
        i++;
    }

    System.out.println(Arrays.toString(inputArray2));
    System.out.println(Arrays.toString(outputArray2));

    System.out.println();


    // Задача 3
    System.out.println("--|| Задача 3 ||--");

    int[] inputArray3 = {4200, 7200, 4900, 5000, 6500};
    boolean[] outputArray3 = new boolean[5];

    int i2 = 0;

    for (int array3 : inputArray3) {
        outputArray3[i2] = array3 > 5000;
        i2++;
    }

    System.out.println(Arrays.toString(inputArray3));
    System.out.println(Arrays.toString(outputArray3));

    System.out.println();


    // Задача 4
    System.out.println("--|| Задача 4 ||--");

    int[] inputArray4 = {6000, 5000, -1000, 3000, -2000};
    boolean[] outputArray4 = new boolean[5];

    int i3 = 0;

    for (int array4 : inputArray4) {
        if (array4 < 0) {
            outputArray4[i3] = false;
            break;
        } else {
            outputArray4[i3] = true;
        }

        i3++;
    }

    System.out.println(Arrays.toString(inputArray4));
    System.out.println(Arrays.toString(outputArray4));

    System.out.println();


    // Задача 5
    System.out.println("--|| Задача 5 ||--");

    int[] inputArray5 = {1_200_000, 1_250_000, 980_300, 1_500_500, 0};
    boolean[] outputArray5 = new boolean[5];

    int i4 = 0;

    for (int array5 : inputArray5) {
        outputArray5[i4] = array5 > 0;
        i4++;
    }

    System.out.println(Arrays.toString(inputArray5));
    System.out.println(Arrays.toString(outputArray5));
}
