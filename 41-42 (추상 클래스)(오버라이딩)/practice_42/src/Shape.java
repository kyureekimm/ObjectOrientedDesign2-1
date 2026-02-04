
public abstract class Shape {
	public int x;
	public int y;
	Shape() {
		this(0, 0);
	}
	Shape(int x, int y) {
		this.x = x;
		this.y = y;
	}
	public abstract double calcArea() {
		
		return -1;
	}
	public String toString() {
		String str = "";
		
		str += "중심좌표: (" + x +", " + y +")"; 
		return str;
	}
}
