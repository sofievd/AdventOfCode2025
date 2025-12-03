package Day2;

import util.FileUtil;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Part1 {
    private static String input;

    public static void main(String[] args) throws FileNotFoundException {

       input = FileUtil.readFileToString("src/main/resources/day 2/test data");
        //input = FileUtil.readFileToString("src/main/resources/day 2/data");

        String[] numberRanges = split(input, ",");

        long sum = 0;

        for(String range : numberRanges) {
            String[] ranges = split(range, "-");
            long minRange = Long.parseLong(ranges[0]);
            long maxRange = Long.parseLong(ranges[1]);

            for (long i = minRange; i <= maxRange; i++) {
                long invalidId = fingInvalidIds(i);
                if(invalidId != 0){
                    System.out.println(invalidId);
                }

                sum += invalidId;
            }

        }
        System.out.println("sum: " +sum);


       /* String[] num = split(ranges[0], "-");

        long minRange = Long.parseLong(num[0]);
        long maxRange = Long.parseLong(num[1]);

        List<String> range = findRange(minRange, maxRange);

        for(String s: range){
            long invalid = fingInvalidIds(Long.parseLong(s));
            System.out.println(invalid);
        }*/


    }

    private static String[] split(String input, String separetor) {
        String[] p = input.split(separetor);
        return p;

    }

    private static List<String> findRange(long start, long end) {
        List<String> range = new ArrayList<>();
        for (long i = start; i <= end; i++) {
            range.add(String.valueOf(i));
        }
        return range;
    }

    private static long fingInvalidIds(long id) {
        long invalidId = 0;
        int length = String.valueOf(id).length();
        String idStringValue = String.valueOf(id);

        if (length % 2 == 0) {
            int mid = length / 2;
            String[] parts = new String[]{idStringValue.substring(0, mid), idStringValue.substring(mid)};
            long part1 = Long.parseLong(parts[0]);
            long part2 = Long.parseLong(parts[1]);

            if (part1 == part2) {
                invalidId = id;
                return invalidId;
            }
        }
        return invalidId;
    }

    /*
    1. read file
    2. split into List/ array
    3. find all numbers in range
    4. find reapeated digits twice EX: 55, 1010. 999 is valid!
    5. reslut is sum of invalid numbers (those that have digits that repeat twice, ONLY twice)
     */

    /*
    REPEAT DIGITS
    1. check length: if even lenght it can be repeated twice
    2. check the digits itself.
     if repeated and length =  counter  -> invalid ID and should be stored for counting.
     if not repeated, keep track of what is and see if a pattern is there. ( maybe use regex? )
     */
}