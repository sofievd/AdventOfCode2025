package util;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class FileUtil {

    public static ArrayList<String> readFile(String fileName) throws FileNotFoundException {
        ArrayList<String> fileInformation = new ArrayList<>();

        File employeeFile = new File(fileName);
        Scanner textFromFile = new Scanner(employeeFile);

        while (textFromFile.hasNextLine()) {
            fileInformation.add(textFromFile.nextLine());
        }


        return fileInformation;
    }

    public static String readFileToString(String fileName) throws FileNotFoundException {
        String fileInformation = "";

        File employeeFile = new File(fileName);
        Scanner textFromFile = new Scanner(employeeFile);

        while (textFromFile.hasNextLine()) {
            fileInformation = textFromFile.nextLine();
        }

        return fileInformation;
    }
}
