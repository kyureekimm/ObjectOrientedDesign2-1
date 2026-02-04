
public class Practice_43 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Shape[] sArray = new Shape[3];
		sArray[0] = new Shape();
		sArray[1] = new Rectangle();
		sArray[2] = new Triangle();
		
		
		System.out.println(sArray[0] instanceof Shape);
		 //sArray[0]라는 참조변수가 현재 Shape 객체를 참조하고 있음 true.
		System.out.println(sArray[0] instanceof Rectangle);
		System.out.println(sArray[0] instanceof Triangle);
		System.out.println(sArray[1] instanceof Shape);
		System.out.println(sArray[1] instanceof Rectangle);
		System.out.println(sArray[1] instanceof Triangle);
		System.out.println(sArray[2] instanceof Shape);
		System.out.println(sArray[2] instanceof Rectangle);
		System.out.println(sArray[2] instanceof Triangle);
	}

}
