import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Maze {

    private char[][] maze;          
    private boolean solvable;       

    public Maze(String filename) {

        maze = new char[20][20];
        solvable = false;

        try {
            Scanner input = new Scanner(new File(filename));

            // read exactly 20 lines
            for (int r = 0; r < 20; r++) {
                String line = input.nextLine();
                // make sure to fill all 20 characters
                for (int c = 0; c < 20; c++) {
                    if (c < line.length()) {
                        maze[r][c] = line.charAt(c);
                    } else {
                        maze[r][c] = '#'; // fill missing chars as wall
                    }
                }
            }

            // skip blank line
            if (input.hasNextLine()) input.nextLine();

            // find start S
            int startR = -1;
            int startC = -1;
            for (int r = 0; r < 20; r++) {
                for (int c = 0; c < 20; c++) {
                    if (maze[r][c] == 'S') {
                        startR = r;
                        startC = c;
                    }
                }
            }

            boolean[][] visited = new boolean[20][20];
            solvable = search(startR, startC, visited);

        } catch (FileNotFoundException e) {
            System.out.println("maze.dat not found");
        }
    }

    private boolean search(int r, int c, boolean[][] visited) {
        if (r < 0 || c < 0 || r >= 20 || c >= 20) return false;
        if (maze[r][c] == '#' || visited[r][c]) return false;
        if (maze[r][c] == 'E') return true;

        visited[r][c] = true;

        return search(r-1,c,visited) || search(r+1,c,visited)
            || search(r,c-1,visited) || search(r,c+1,visited);
    }

    public String toString() {
        if (solvable) return "Maze: YES";
        else return "Maze: NO";
    }
}
