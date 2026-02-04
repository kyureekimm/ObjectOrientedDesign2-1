import java.util.Scanner;
import java.util.ArrayList;

public class Practice_70 {
    public static void main(String[] args) {
		// 여기에 필요한 코드를 작성하세요.
        Scanner sc = new Scanner(System.in);
        
        ArrayList<Double> dArray = new ArrayList<>();
        //심사위원 수 입력
        int num = sc.nextInt();
        
        for (int i = 0; i < num; i++) {
            dArray.add(sc.nextDouble());
        }
        
        System.out.print("입력된 점수: ");
        for (int i = 0; i < num; i++) { 
            if ( i % 2 == 0) 
                System.out.println();
            System.out.print(String.format("%.4f", dArray.get(i)) + "     ");
           
        }
        
        System.out.println();
        System.out.print("\n평균값: ");
        String str = String.format("%.4f", getAve(dArray));
        System.out.println(str);
        
        System.out.print("가장 높은 점수: ");
        str = String.format("%.4f", findMax(dArray));
        System.out.println(str);
        
        System.out.print("가장 낮은 점수: ");
        str = String.format("%.4f", findMin(dArray));
        System.out.println(str);
        
        System.out.print("\n최고점과 최저점을 제외한 결과:");
        for (int i = 0; i < num - 2; i++) {
            if ( i % 2 == 0) 
                System.out.println();
            str = String.format("%.4f", dArray.get(i));
            System.out.print(str + "     ");
        }
        
        System.out.println();
        System.out.print("\n최종 점수: ");
        str = String.format("%.4f", getAve(dArray));
        System.out.println(str);
        
        sc.close();
    }
    
    public static Double findMax(ArrayList<Double> scores) {
        Double max = scores.get(0);
        for (int i = 1; i < scores.size(); i++) {
            if (max < scores.get(i))
                max = scores.get(i);
        }
        scores.remove(max);
        return max;
    }
    public static Double findMin(ArrayList<Double> scores) {
        Double min = scores.get(0);
        for (double x : scores) {
            if (min > x)
                min = x;
        }
        scores.remove(min);
        return min;
    }
    public static Double getAve(ArrayList<Double> scores) {
        double total = 0;
        for (double x : scores) {
            total += x;
        }
        double ave = total / scores.size();
        return ave;
    }
    
} 