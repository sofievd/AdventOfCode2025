package Day1;

import util.FileUtil;

import java.io.FileNotFoundException;
import java.util.List;

public class Part2 {

    private static List<String> inputList;

    public static void main(String[] args) throws FileNotFoundException {
        inputList = FileUtil.readFile("src/main/resources/day 1/data  part 1");
        //inputList = FileUtil.readFile("src/main/resources/day 1/test data part 1");
        int numOfTimesZero = 0;
        int startingNum = 50;
        for (String line : inputList) {
            System.out.println(line);
            numOfTimesZero += (getNumber(line)/100);

            int total = calculateNumber(getDirection(line), startingNum, getNumber(line));

            numOfTimesZero += roundCheck(total,startingNum);
            total = checkInBounds(total);
            startingNum = total;

            System.out.println("total: " + total);
            if (total == 0) {
                numOfTimesZero++;
            }
            //System.out.println("has passed 0: " + numOfTimesZero +" times");
        }
        System.out.println(numOfTimesZero);
    }

    private static String getDirection(String input) {
        return input.substring(0, 1);
    }

    private static int getNumber(String input) {
        String numberString = input.substring(1);
        int number = Integer.parseInt(numberString);

        return number;
    }

    private static int calculateNumber(String rightOrLeft, int startNumber, int number) {
        int total = 0;
        int numToCaluclate = number % 100;
        if (rightOrLeft.equals("R")) {
            total = startNumber + numToCaluclate;
        }
        if (rightOrLeft.equals("L")) {
            total = startNumber - numToCaluclate;
        }
        return total;
    }

    private static int checkInBounds(int number) {
        if (number < 0) {

            return 100 + (number%100);
        }
        if (number > 99) {

            return number % 100;
        }
        return number;
    }
    private static int roundCheck(int number, int startingNum) {
        if(startingNum != 0){
            if (number < 0) {
               // System.out.println(1);
                return 1;
            }
            if (number > 100) {
                //System.out.println(2);
                return 1;
            }
        }

        return 0;
    }


    /*
    1. read input
    2. identify Left or right for calculation
    3. Left = minus, Right = plus
    4. if new number is over 99 it will be starting from 0 again

    same with negative numbers, they will be deducted from 99
    EX. 100 = 0, same with n EX -1 = 99
5. and count how many times it would pass 0 troughout the calculation
    5. calculate the numbers.
    6. keep track of when the number is 0.


     */


}
