class Main{
    static void main(String...args){

        int[] numbers = {5, 10, 15, 20, 25};
        System.out.println(numbers[0]);
        System.out.println(numbers[numbers.length -1 ]);

        int[] number = {2, 4, 6, 8, 10};
        for (int i = 0; i <=number.length -1; i++){
            System.out.println(number[i]);
        }

        int[] array = {12, 45, 7, 89, 34};
        int largest = array[0];
        for (int i = 1; i <= array.length - 1; i++){
            if (largest < array[i]){
                largest = array[i];
            }
        }
        System.out.println(largest);

        int[] array2 = {56, 23, 78, 4, 19};
        int smallest = array2[0];
        for (int i = 0; i <= array2.length - 1; i++){
            if (smallest > array2[i]){
                smallest = array2[i];
            }
        }
        System.out.println(smallest);

        int[] array3 = {10, 20, 30, 40, 50};
        int total = 0;
        for (int i = 0; i <= array3.length - 1; i++){
            total += array3[i];
        }
        System.out.println(total);
    }
}
