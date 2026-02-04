
public class Practice_25 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Date obj1 = new Date(2007, 2, 18);
		String s1 = obj1.toString();
		
		Date obj2 = new Date(2006, 3, 2);
		String s2 = obj2.toString();
		
		Date obj3 = new Date(2007, 2, 27);
		String s3 = obj3.toString();
		
		Date obj4 = new Date(2007, 3, 2);
		String s4 = obj4.toString();
		
		Date obj5 = new Date();
		obj5.setYear(2007);
		obj5.setMonth(4);
		obj5.setDay(20);
		String s5 = obj5.toString();
		
		Date obj6 = new Date(2007, 4, 26);
		String s6 = obj6.toString();
		
		System.out.println("오늘은 " + s1 + "입니다.");
		System.out.println("내가 동덕여자대학교 입학한 날짜는 " + s2 + "입니다.");
		System.out.println("2007학년도 개강일은 " + s3 + "에서 " + s4 + "로 변경되었습니다.");
		System.out.println("중간고사 기간은 " + s5 + "부터 " + s6 + "까지 입니다.");
	}

}
