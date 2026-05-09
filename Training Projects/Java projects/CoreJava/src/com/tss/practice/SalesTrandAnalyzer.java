package com.tss.practice;

public class SalesTrandAnalyzer {

    public static void main(String args[]){

        int[] sales = {120, 135, 140, 100, 90, 110, 150, 160};

        int currentDrop=0 , largestDrop = 0 , dropStartDay = 0;

        int currentStreak = 1 , maxStreak= 1;
        int streakStartIndex =0;
        int maxStreakStart = 0 , maxStreakEnd = 0;

        int sum =0;

        for(int i =0; i < sales.length -1 ; i++){

            sum += sales[i];

            currentDrop = sales[i] - sales[i+1];

            if(currentDrop > largestDrop){
                largestDrop = currentDrop;
                dropStartDay = i + 1;
            }

            if(sales[i] <= sales[i + 1]){
                currentStreak++;

                if(currentStreak > maxStreak){
                    maxStreak = currentStreak;
                    maxStreakStart = streakStartIndex;
                    maxStreakEnd = i+ 1;
                }
            }else{
                currentStreak = 1;
                streakStartIndex = i + 1;
            }
        }

        sum += sales[sales.length - 1];
        double average = (double) sum / sales.length;

        System.out.println("===== Sales Trend Analysis =====");
        System.out.printf("Average Sale: %.2f%n", average);

        System.out.println("Largest Drop: " + largestDrop + " (between Day "
                + dropStartDay + " and Day " + (dropStartDay + 1) + ")");

        System.out.println("Max Increasing Streak: " + maxStreak + " days");
        System.out.print("Streak Values: ");
        for (int i = maxStreakStart; i <= maxStreakEnd; i++) {
            System.out.print(sales[i] + " ");
        }
    }
}
