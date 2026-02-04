
public class Rectangle extends Shape implements Drawable{
	public void draw() {
		String str = "";
		str += "사각형, ";
		str += toString();
		System.out.println(str);
	}
	
	public double length;
	public double width;
	
	void setLength(int length) {this.length = length;}
	void setWidth(int width) {this.width = width;}
	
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
	Rectangle(int x, int y, double length, double width) {
		super(x, y);
		this.length = length;
		this.width = width;
	}
	public double calcArea() {
		return length * width;
	}
	public String toString() {
		String str = "";
		
		str += super.toString();
		str += ", 가로: " + String.format("%.2f", length);
		str += ", 세로: " + String.format("%.2f", width);
		str += ", 면적: " + String.format("%.2f", calcArea());
		
		return str;
	}
}
