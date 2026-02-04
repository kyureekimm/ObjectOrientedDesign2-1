
public class Practice_23 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] array = new int[3][4];
		
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 4; j++) {
				array[i][j] = (int) Math.pow(10, i) * (j+1);
			}
		}
		
		int[] rowSum = new int[3]; //행의 합
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 4; j++) {
				rowSum[i] += array[i][j];
				System.out.print(array[i][j] + "\t");
			}
			System.out.println(rowSum[i]);
		}
		
		int total = 0;
		for (int i = 0; i < 3; i++) {
			total += rowSum[i];
		}
		int[] colSum = new int[4];  //열의 합
		for (int j = 0; j < 4; j++) {
			for (int i = 0; i < 3; i++){
				colSum[j] += array[i][j];
			}
			System.out.print(colSum[j] + "\t");	
		}
		System.out.print(total);
		
		
		
	}

}
