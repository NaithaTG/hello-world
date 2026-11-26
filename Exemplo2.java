
public class Exemplo2 {

	public static void main(String[] args) {
		
		//matriz de números sequenciais de 1 a 20
		
		int matriz [][] = new int [4][5];
		int contador=1;
		
		for (int i=0; i<matriz.length; i++) { //altura
			for(int j=0; j<matriz[i].length; j++) { //largura
				System.out.print(matriz[i][j] + " ");
				matriz[i][j]=contador;
				contador++;
			}
		}	
		
		for (int i=0; i<matriz.length; i++) {
			for(int j=0; j<matriz[i].length; j++) {
				System.out.print(matriz[i][j] + " ");
			}
			System.out.println();
		}

	}

}
