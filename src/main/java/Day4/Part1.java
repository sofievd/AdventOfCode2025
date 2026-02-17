package Day4;

import util.FileUtil;

import java.io.FileNotFoundException;
import java.util.List;

public class Part1 {

    private static List<String> lines;

    public static void main(String[] args) throws FileNotFoundException {

        lines = FileUtil.readFile("src/main/resources/Day4/data");

        char[][] grid = buildGrid(lines);
        int result = countCellsToAccess(grid);
        System.out.println(result);

    }

    private static int countCellsToAccess(char[][] grid) {
        int rows = grid.length;
        int collumns = grid[0].length;
        int count = 0;

        for (int row = 0; row < rows; row++) {
            for (int collumn = 0; collumn < collumns; collumn++) {

                if (grid[row][collumn] == '@') {
                    int neighbors = countNeighbors(grid, row, collumn);

                    if (neighbors < 5) {   // fewer than 4 real neighbors ( the current cell is also counted as a neighbors)
                        count++;
                    }
                }
            }
        }

        return count;
    }



    private static char[][] buildGrid(List<String> lines) {
        int rows = lines.size();
        int cols = lines.get(0).length();

        char[][] grid = new char[rows][cols];
        for (int r = 0; r < rows; r++) {
            grid[r] = lines.get(r).toCharArray();
        }

        return grid;
    }

    private static int countNeighbors(char[][] grid, int row, int col) {

        int rows = grid.length;
        int cols = grid[0].length;
        int count = 0;

        // to generate all possibilities of the neighboring cells.
        for (int rowOffset = -1; rowOffset <= 1; rowOffset++) {
            for (int colOffset = -1; colOffset <= 1; colOffset++) {

                int neighborRow = row + rowOffset;
                int neighborCol = col + colOffset;

                //checks bounds
                if (neighborRow >= 0 && neighborRow < rows &&
                        neighborCol >= 0 && neighborCol < cols &&
                        grid[neighborRow][neighborCol] == '@') {

                    count++;
                }
            }
        }

        return count;
    }

}

