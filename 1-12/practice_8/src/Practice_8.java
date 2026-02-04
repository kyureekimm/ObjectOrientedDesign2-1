//컴퓨터학과 20220746 김규리
import java.util.Random;
public class Practice_8 {

	public static void main(String[] args) {
		Random rg = new Random();
		
		for (int i = 0; i < 10; i++) {
			int x = rg.nextInt(100);
			System.out.print(x + "\t");
		}
		

	}

}
