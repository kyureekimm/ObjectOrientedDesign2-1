
public class Rectangle extends Shape {
	public double length;
	public double width;
	
	Rectangle() {
		super();
		this.length = 0;
		this.width = 0;
	}
	Rectangle(int length) {
		super();
		this.length = length;
		this.width = 0;
	}
	Rectangle(int length, double width) {
		super();
		this.length = length;
		this.width = width;
	}
	public double calcArea() {
		return length * width;
	}
	public String toString() {
		String str = "";
		
		str += super.toString();
		str += ", 가로: " + String.format("%.2f", width);
		str += ", 세로: " + String.format("%.2f", length);
		str += ", 면적: " + String.format("%.2f", calcArea());
		
		return str;
	}
}
