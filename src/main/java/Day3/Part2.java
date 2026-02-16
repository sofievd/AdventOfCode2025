package Day3;

import util.FileUtil;

import java.io.FileNotFoundException;
import java.util.List;

public class Part2 {
    public static void main(String[] args) throws FileNotFoundException {



       // List<String> inputList = FileUtil.readFile("src/main/resources/Day3/test data");
        List<String> inputList = FileUtil.readFile("src/main/resources/Day3/data");
        long sum = 0;

        for (String line : inputList) {
            //System.out.println(line);
            long number = largestSubsequence(line, 12);
            //System.out.println(number);
            sum += number;
        }
        System.out.println(sum);
    }

    private static long largestSubsequence(String batteryBank, int J) {
        int batteryBankLength = batteryBank.length();
        int remove = batteryBankLength - J;
        char[] result = new char[J];
        int length = 0;

        for (int i= 0; i<batteryBankLength; i++) {
            char ch = batteryBank.charAt(i);

           while ( length > 0 && result[length -1] < ch && remove > 0) {
               length --;
               remove--;
           }
           if(length < J){
               result[length] = ch;
               length++;
           }else{
               remove --;
           }

        }
        String number = new String(result);
       return Long.parseLong(number);
    }
}
