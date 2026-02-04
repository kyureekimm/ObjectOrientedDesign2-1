
public class Practice_65 {

	public static void main(String[] args) {
		
		// 1번째 객체 – 키와 몸무게 모두 정수
		HealthData<Integer, Integer> a1 = new HealthData<Integer, Integer>("김동덕", 150, 50);
		System.out.println(a1.toString());
		
		// 2번째 객체 – 키는 정수, 몸무게는 실수
		HealthData<Integer, Double> a2 = new HealthData<Integer, Double>("홍길동", 180, 100.35);
		System.out.println(a2.toString());
		
		// 3번째 객체 – 키는 실수, 몸무게는 정수
		HealthData<Double, Integer> a3 = new HealthData<Double, Integer>("성춘향", 156.7, 65);
		System.out.println(a3.toString());
		
		System.out.println("3사람 체중의 합: " + (a1.getWeight() + a2.getWeight() + a3.getWeight() ));
		
		
	}

}
