import java.util.*;
public class Main {
static class Pair {
int row, col;
Pair(int r, int c) {
this.row = r;
this.col = c;
}
}
public static int orangesRotting(int[][] grid) {
int rows = grid.length;
int cols = grid[0].length;
Queue<Pair> queue = new LinkedList<>();
int fresh = 0;
// Step 1: Add all rotten oranges and count fresh ones
for (int i = 0; i < rows; i++) {
for (int j = 0; j < cols; j++) {
if (grid[i][j] == 2) {
queue.add(new Pair(i, j));
} else if (grid[i][j] == 1) {
fresh++; 
}
}
}
int[][] directions = {{1,0}, {-1,0}, {0,1}, {0,-1}};
int minutes = 0;
// Step 2: BFS traversal
while (!queue.isEmpty() && fresh > 0) {
int size = queue.size();
for (int i = 0; i < size; i++) {
Pair p = queue.poll();
for (int[] dir : directions) {
int newRow = p.row + dir[0];
int newCol = p.col + dir[1];
if (newRow >= 0 && newRow < rows && newCol >= 0 && newCol < cols && grid[newRow][newCol] == 1) {
grid[newRow][newCol] = 2;
fresh--;
queue.add(new Pair(newRow, newCol));
} 
}
}
minutes++;
}
return fresh == 0 ? minutes : -1;
}
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.print("Enter number of rows: ");
int rows = sc.nextInt();
System.out.print("Enter number of columns: ");
int cols = sc.nextInt();
int[][] grid = new int[rows][cols];
System.out.println("Enter the grid values (0=empty, 1=fresh, 2=rotten):");
for (int i = 0; i < rows; i++) {
for (int j = 0; j < cols; j++) {
grid[i][j] = sc.nextInt();
}
}
int result = orangesRotting(grid); 
if (result == -1) {
System.out.println("All oranges cannot rot completely.");
} else {
System.out.println("Minimum minutes to rot all oranges: " + result);
}
sc.close();
}
}