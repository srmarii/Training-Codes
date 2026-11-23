package study;

import java.util.Arrays;

/*
SummingDigitArrays
add([7], [4]) should return [1,1] (7 + 4 = 11)
add([9,9,5], [1,0]) should return [1,0,0,5] (995 + 10 = 1005)
- o primeiro array sempre vai ser maior
*/

public class SummingDigitsArrays3 {
     public int[] returnTheSum(int num1[], int num2[]){
        int num1Int=0, num2Int=0, sum, sumVector[] = new int[num1.length + 1];

        for(int num: num1){
            //[1,0,0,5]
            //num1Int = 1
            //num1Int = 1 * 10 = 10 + 0 = 10
            //num1Int = 10 * 10 = 100 + 0 = 100
            //num1Int = 100 * 10 = 1000 + 5 = 1005
            num1Int = (num1Int * 10) + num;
        }

        for(int num: num2){
            num2Int = (num2Int * 10) + num;
        }

        sum = num1Int + num2Int;

        for(int i = sumVector.length - 1; i >= 0; i--){
            sumVector[i] = sum % 10; 
            sum /= 10;
        }


        return sumVector;
     }

     public static void main(String[] args) {
        SummingDigitsArrays3 summingDigitsArrays3 = new SummingDigitsArrays3();

        int num1[] = {9,9,5};
        int num2[] = {1,0};

        System.out.println(Arrays.toString(summingDigitsArrays3.returnTheSum(num1, num2)));
     }
}
