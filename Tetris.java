
import java.util.*;

public class Tetris {
	
	public static char[][]getTetrimonos(int num){
		
		if(num==2) {
			return new char[][] {
				{' ','#'},
				{'#','#'},
				{'#',' '}
			};
		}
		
		if(num==3) {
			return new char[][]{
				{'#',' '},
				{'#','#'},
				{'#',' '}
			};
		}
		
		if(num==4) {
			return new char[][]{
				{' ',' ','#'},
				{' ',' ','#'},
				{'#','#','#'}
			};
		}
		
		if(num==5) {
			return new char[][]{
				{'#','#','#'}
			};
		}
		
		return new char[1][1];
		
	}
	
	//Copy tetrimonos copy
	public static char[][]rotate(int tetrimonos, int rotate){
		
		if(tetrimonos==1) {
			return new char[][]{
				{'#','#'},
				{'#','#'}
			};
		}
		else {
			char tetrimono[][]= getTetrimonos(tetrimonos);
			for(int r=1; r<=rotate; r++) {
				char t[][]= new char[tetrimono[0].length][tetrimono.length];
				for(int i=0; i< tetrimono.length; i++) {
					for(int j=0; j< tetrimono[0].length; j++) {
						t[j][tetrimono.length-1-i]= tetrimono[i][j];
					}
				}
				tetrimono= t;
			}
			return tetrimono; 
		}
	}
}
