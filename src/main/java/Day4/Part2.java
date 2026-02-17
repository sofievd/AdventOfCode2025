package Day4;

import util.FileUtil;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;

public class Part2 {

    private static List<String> lines;

    public static void main(String[] args) throws FileNotFoundException {

        lines = FileUtil.readFile("src/main/resources/Day4/data");

        char[][] grid = buildGrid(lines);
        int result = countCellsToAccessAndAfterRemoving(grid);
        System.out.println(result);

    }

    private static int countCellsToAccessAndAfterRemoving(char [][] grid){
        int rows = grid.length;
        int cols = grid[0].length;
        int totalRemoved = 0;

        while (true) {
            boolean changed = false;

            // We need to track which cells to remove this pass
            List<int[]> toRemove = new ArrayList<>();

            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) {

                    if (grid[r][c] == '@') {
                        int neighbors = countNeighbors(grid, r, c);

                        if (neighbors < 5) { // fewer than 4 surrounding neighbors
                            toRemove.add(new int[]{r, c});
                            changed = true;
                        }
                    }
                }
            }

            if (!changed) break;

            // Remove all weak cells this round
            for (int[] cell : toRemove) {
                grid[cell[0]][cell[1]] = '.';
                totalRemoved++;
            }
        }

        return totalRemoved;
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
