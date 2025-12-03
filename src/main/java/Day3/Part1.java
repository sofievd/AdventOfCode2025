package Day3;

import util.FileUtil;

import java.io.FileNotFoundException;
import java.util.List;

public class Part1 {

    public static void main(String[] args) throws FileNotFoundException {
        /*
        1. Read in file
        2. for each line find largest number, get its position
        3. find second largest number, get its position.
        4. Get numbers for each index/ position
        5. compare positions and place numbers in correct order.
        6. Sum up these numbers

         */

        //inputList = FileUtil.readFile("src/main/resources/Day3/test data");
        List<String> inputList = FileUtil.readFile("src/main/resources/Day3/data");
        int sum = 0;

        for (String line : inputList) {
            //System.out.println(line);
            int number = findHighestNumberIndex(line);
            //System.out.println(number);
            sum += number;
        }
        System.out.println(sum);
    }

    private static int findHighestNumberIndex(String batteryBank) {
        int largestNumber = 0;

        for (int i = 0; i < batteryBank.length() - 1; i++) {
            for (int j = i + 1; j < batteryBank.length(); j++) {
                char firstNumber = batteryBank.charAt(i);
                char secondNumber = batteryBank.charAt(j);
                String number = firstNumber+""+secondNumber;

                if(Integer.parseInt(number) > largestNumber){
                    largestNumber = Integer.parseInt(number);
                }
            }
        }
        return largestNumber;
    }
}
