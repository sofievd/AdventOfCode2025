package day5;

import util.FileUtil;

import java.io.FileNotFoundException;
import java.util.*;

public class Part2 {

    private static List<String> inputList;

    public static void main(String[] args) throws FileNotFoundException {

        // read file
        // get ranges
        // get the intervals as arrays
        // sort the intervals in order from small to big in numbers
        //

        inputList = FileUtil.readFile("src/main/resources/day5/data");

        List<long[]> ranges = new ArrayList<>();
        List<String> idRanges = getIdRanges();
        for (String range : idRanges) {
            String[] rangesString = split(range, "-");
            long start = Long.parseLong(rangesString[0]);
            long end = Long.parseLong(rangesString[1]);
            ranges.add(new long[]{start, end});
        }


        // sorting the arrays in the list, by the first value of the pairs.
        ranges.sort(Comparator.comparingLong(a -> a[0]));

        long total = 0;

        // get the first intervall of the ranges
        long currentStart = ranges.get(0)[0];
        long currentEnd = ranges.get(0)[1];

        // loop through the remaining intervals starting from 1 since the first are in the current start and end.
        for (int i = 1; i < ranges.size(); i++) {
            long[] next = ranges.get(i);

            //checks if the next starting point of a range falls inside the current one.
            // If it does then they overlap and get merged.
            // If not, they do not overlap and the total can be ser
            if (next[0] <= currentEnd) {
                // the biggest of the 2 will become the new endpoint.
                currentEnd = Math.max(currentEnd, next[1]);
            } else {
                // count how many number there are in the intervall and prepare the next interval.
                //formula for counting total : end-start + 1
                total += (currentEnd - currentStart + 1);
                currentStart = next[0];
                currentEnd = next[1];
            }
        }

        // the last range is calulated separtly since the loop will finish before getting to that one.
        total += currentEnd - currentStart + 1;

        System.out.println(total);

    }

    private static List<String> getIdRanges() {
        List<String> ranges = new ArrayList<>();

        for (String s : inputList) {
            if (s.contains("-")) {
                ranges.add(s);
            }
        }
        return ranges;
    }

    private static String[] split(String input, String separetor) {
        String[] p = input.split(separetor);
        return p;

    }

}
