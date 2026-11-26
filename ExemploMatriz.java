
public class ExemploMatriz {

	public static void main(String[] args) {
		
		
		int matriz[][] = new int [5][2];
		
		matriz[0][0]=4;
		matriz[0][1]=5;
		matriz[1][0]=6;
		matriz[1][1]=7;
		matriz[2][0]=8;
		matriz[2][1]=9;
		matriz[3][0]=10;
		matriz[3][1]=11;
		matriz[4][0]=12;
		matriz[4][1]=13;
		
		
		for (int i=0; i<matriz.length; i++) {
			for(int j=0; j<matriz[i].length; j++) {
				System.out.print(matriz[i][j] + " ");
			}
			System.out.println();
		}
		
		

	}

}
