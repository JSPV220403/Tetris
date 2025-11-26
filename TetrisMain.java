import java.util.*;


public class TetrisMain {
	public static void main(String args[]) {
		Scanner sc= new Scanner(System.in);
		int startRow;
		int tempStartRow;
		int startCol;
		int rotation;
		int blocks;
		int score = 0;
		char[][] tetrominus;
		char[][] board= new char[10][10];
		for(int i=0; i< board.length; i++) {
			Arrays.fill(board[i], '.');
		}
		
		while(true) {
			
			System.out.println("\n"
					+ "1. Square shape\n"
					+ "2. Z shape\n"
					+ "3. T shape\n"
					+ "4. L sahpe\n"
					+ "5. I shape\n"
					+ "Enter what you want");
			blocks= sc.nextInt();
			System.out.println("Enter start row: ");
			startRow= sc.nextInt();
			tempStartRow= startRow;
			System.out.println("Enter Start Column: ");
			startCol= sc.nextInt();
			System.out.println("Enter number of Rotations: ");
			rotation= sc.nextInt();
			tetrominus= Tetris.rotate(blocks, rotation);
			
			while(moveDown(tetrominus, tempStartRow, startCol, board)) {
				tempStartRow++;
			}
			tempStartRow--;
			if(tempStartRow>=0 && tempStartRow>=startRow) {
				placeTetrominus(tempStartRow, startCol, tetrominus,board);
				int cleared = clearFullRows(board);
		        if (cleared > 0) {
		            score += cleared * 100;  // 100 points per row
		            System.out.println("Rows cleared: " + cleared + " | Score: " + score);
		        }
			}
			printBoard(board);
		}
	}

	private static void printBoard(char[][] board) {
		// TODO Auto-generated method stub
		for(int i=0; i< board.length;i++) {
			for(int j=0; j< board[0].length; j++) {
				System.out.print(board[i][j]+" ");
			}
			System.out.println();
		}
	}

	private static void placeTetrominus(int tempStartRow, int startCol, char[][] tetrominus, char[][] board) {
		// TODO Auto-generated method stub
		for(int i=0; i< tetrominus.length; i++) {
			for(int j= 0; j< tetrominus[0].length; j++) {
				if(tetrominus[i][j]=='#')
					board[i+tempStartRow][j+startCol]= '#';
			}
		}
	}

	private static boolean moveDown(char[][] tetrominus, int tempStartRow, int startCol, char[][] board) {
		// TODO Auto-generated method stub
		for(int i=0; i< tetrominus.length; i++) {
			for(int j=0; j< tetrominus[0].length; j++) {
				if(tetrominus[i][j]=='#') {
					if(i+tempStartRow< board.length && j+startCol< board[0].length && board[i+tempStartRow][j+startCol]=='.') {
						continue;
					}
					else {
						return false;
					}
				}
			}
		}
		
		return true;
	}
	
	private static int clearFullRows(char[][] board) {
	    int rowsCleared = 0;
	    for (int i = board.length - 1; i >= 0; i--) {
	        boolean fullRow = true;
	        for (int j = 0; j < board[0].length; j++) {
	            if (board[i][j] != '#') {
	                fullRow = false;
	                break;
	            }
	        }

	        if (fullRow) {
	            rowsCleared++;

	            // Shift all rows above down by one using a simple loop
	            for (int k = i; k > 0; k--) {
	                for (int j = 0; j < board[0].length; j++) {
	                    board[k][j] = board[k - 1][j];
	                }
	            }

	            // Reset top row to empty
	            for (int j = 0; j < board[0].length; j++) {
	                board[0][j] = '.';
	            }

	            // After shifting, check the same row index again
	            i++;
	        }
	    }
	    return rowsCleared;
	}

}
