package day5;

import util.FileUtil;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;

public class Part1 {


    private static List<String> inputList;
    public static void main(String[] args) throws FileNotFoundException {

        // read file
        // get ranges
        // get the ids
        //check if the ids are in any of the ranges.
        // want to be sure the ids that are in a range are not counted twice if they are in another range.

        inputList = FileUtil.readFile("src/main/resources/day5/data");

        List<String> ids = getIds();
        List<String> idRanges = getIdRanges();
        int count = 0;

        for(String s: ids){
            long number = Long.parseLong(s);
            for(String range: idRanges){
                String[] ranges = split(range, "-");
                long minRange = Long.parseLong(ranges[0]);
                long maxRange = Long.parseLong(ranges[1]);

                if(number >= minRange && number <= maxRange){
                    count++;
                    break;

                }
            }
        }

        System.out.println(count);
    }

    private static List<String> getIdRanges(){
        List<String> ranges = new ArrayList<>();

        for(String s: inputList){
            if(s.contains("-")){
                ranges.add(s);
            }
        }
        return ranges;
    }

    private static List<String> getIds(){
        List<String> ids = new ArrayList<>();

        for(String s: inputList){
            if(!s.contains("-") && !s.isBlank()){
                ids.add(s);
            }
        }
        return ids;
    }


    private static String[] split(String input, String separetor) {
        String[] p = input.split(separetor);
        return p;

    }

}
