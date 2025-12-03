package Day1;

import util.FileUtil;

import java.io.FileNotFoundException;
import java.util.List;

public class Part1 {

    private static List<String> inputList;

    public static void main(String[] args) throws FileNotFoundException {
        inputList = FileUtil.readFile("src/main/resources/day 1/data  part 1");
       //inputList = FileUtil.readFile("src/main/resources/day 1/test data part 1");
        int numOfTimesZero = 0;
        int total = 50;
        for (String line : inputList) {
            System.out.println(line);
            total = calculateNumber(getDirection(line), total, getNumber(line));
            System.out.println("total: " + total);
            if (total == 0) {
                numOfTimesZero++;
            }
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
        if (rightOrLeft.equals("R")) {
            int numToCaluclate = number % 100;
            total = startNumber + numToCaluclate;
        }
        if (rightOrLeft.equals("L")) {
            int numToCaluclate = number % 100;
            total = startNumber - numToCaluclate;
        }
        return checkInBounds(total);
    }

    private static int checkBounds(int number) {
        if (number < 0) {
            System.out.println(number);
            return 100 + number;
        }
        if (number > 99) {
            System.out.println(number);
            return number - 100;
        }

        return number;
    }

    private static int checkInBounds(int number) {
        if (number < 0) {
            //System.out.println("modulo:" +number % 100);
            return 100 + (number%100);
        }
        if (number > 99) {
            //System.out.println("modulo:" + number % 100);
            return number % 100;
        }
        return number;
    }

    /*
    1. read input
    2. identify Left or right for calculation
    3. Left = minus, Right = plus
    4. if new number is over 99 it will be starting from 0 again.
    same with negative numbers, they will be deducted from 99
    EX. 100 = 0, same with n EX -1 = 99

    5. calculate the numbers.
    6. keep track of when the number is 0.


     */


}
