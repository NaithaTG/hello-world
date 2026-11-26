

public class Ex1LMatriz {

	public static void main(String[] args) {
		
		
		int matriz [][] = new int [12][2];
		
		matriz[0][0]=1;
		matriz[0][1]=5;
		matriz[1][0]=2;
		matriz[1][1]=7;
		matriz[2][0]=3;
		matriz[2][1]=9;
		matriz[3][0]=4;
		matriz[3][1]=11;
		matriz[4][0]=5;
		matriz[4][1]=13;
		matriz[5][0]=6;
		matriz[5][1]=5;
		matriz[6][0]=7;
		matriz[6][1]=7;
		matriz[7][0]=8;
		matriz[7][1]=9;
		matriz[8][0]=9;
		matriz[8][1]=11;
		matriz[9][0]=10;
		matriz[9][1]=13;
		matriz[10][0]=11;
		matriz[10][1]=13;
		matriz[11][0]=12;
		matriz[11][1]=13;
		
		
		for (int i=0; i<matriz.length;i++) {
			System.out.println("O lucro do " + matriz[i][0] + " foi de R$ " + matriz[i][1]);
			
			
		}
		
	}

}
