public class Multiarray {
    public static void main(String[] args) {
        // int nums [][] = new int [3][4];
        //  for (int i = 0; i<3; i++){
        //     for (int j = 0; j<4; j++){
        //         System.out.print(nums[i][j] + " ");
        //     }
        //      System.out.println("  ");
        //  }
        // int[] numbers = { 45, 22, 89, 16 , 90 , 33};
        // int max = numbers[0];
        // int min = numbers[0];
        // for (int num : numbers){
        //    if(num > max ){
        //     max = num;
        //    }
        //    if(num < min){
        //    min = num;
        //    }
        // }
        // System.err.println("largest : " +max);
        // System.err.println("lowest : " +min);

        int[] numbers = { 45, 22, 89, 16 , 90 , 33};
        int max = numbers[0];
        int min = numbers[0];
        // using for each loop and get samw output
        for(int i= 0 ; i< numbers.length; i++){ 
           if(numbers[i] > max ){
             max = numbers[i];
            }
           if(numbers[i] < min){
           min = numbers[i];
           }
          }
        System.err.println("largest : " +max);
        System.err.println("lowest : " +min);

    }
}
