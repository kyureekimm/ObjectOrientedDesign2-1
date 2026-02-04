
public class Rectangle extends Shape implements Drawable{
	public void draw() {
		System.out.print("사각형, ");
		System.out.println(toString());
	}
	public void move(int dx, int dy) {
	      super.move(dx, dy);
	   }

	public double length;
	public double width;
	
	void setLength(double length) {this.length = length;}
	void setWidth(double width) {this.width = width;}
	
	Rectangle() {
		super();
	}
	Rectangle(int x, int y, double length) {
		super(x, y);
		this.length = length;
	}
	Rectangle(int x, int y, double length, double width) {
		super(x, y);
		this.length = length;
		this.width = width;
	}
	
	@Override
	public double calcArea() {
		return length * width;
	}
	
	@Override
	public String toString() {
		String str = "";
		
		str += ": 사각형, 중심좌효: (" + getX() + ", " + getY();
		str += ", 가로: " + String.format("%.2f", length);
		str += ", 세로: " + String.format("%.2f", width);
		str += ", 면적: " + String.format("%.2f", calcArea());
		
		return str;
	}
}
