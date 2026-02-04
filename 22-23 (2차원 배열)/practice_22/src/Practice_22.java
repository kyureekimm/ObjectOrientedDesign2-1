
public class Practice_22 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] array = new int[3][4];
		
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 4; j++) {
				array[i][j] = (int) Math.pow(10, i) * (j+1);
			}
		}
		
		System.out.println("배열만 출력");
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 4; j++) {
				System.out.print(array[i][j] + "\t");
			}
			System.out.println();
		}
		
		System.out.println("합과 함께 출력");
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 4; j++) {
				System.out.print(array[i][j] + "\t");
			}
			System.out.println();
		}
		
		int[] colSum = new int[4];  //열의 합
		for (int j = 0; j < 4; j++) {
			for (int i = 0; i < 3; i++){
				colSum[j] += array[i][j];
			}
			System.out.print(colSum[j] + "\t");
			
		}
		
	}

}
