package com.pluralsight;

import java.util.Arrays;

public class TestStatistics {
    public static void main(String[] args) {

        int[] testScore = {5 , 2, 4 ,2, 5, 20, 3, 6, 3,56 };

        System.out.println(average(testScore));
        System.out.println(largest(testScore));
        System.out.println(lowest(testScore));
        System.out.println(median(testScore));




    }

    public static double median(int[]numbers){
        Arrays.sort(numbers);
        int i = numbers.length;
        if (i % 2 == 1)
            return numbers[i / 2];
            else
                return (numbers[i / 2] - 1) + numbers[i/2] / 2.0;
    }

    public static int average(int[]numbers){
        int sum = 0;

        for (int number : numbers) sum = sum + number;


        return sum / numbers.length;
    }

    public static int largest(int[] numbers){
        int highScore = numbers[0];

        for(int i = 1; i < numbers.length; i+= 1)
           if (numbers[i] > highScore)
               highScore = numbers[i];
        return highScore;



    }
    public static int lowest(int[] numbers){
        int lowScore = numbers[0];

        for(int i = 1; i < numbers.length; i+= 1)
            if (numbers[i] < lowScore)
                lowScore = numbers[i];
        return lowScore;



    }
}
