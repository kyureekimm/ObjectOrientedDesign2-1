
public class Triangle extends Shape {
	

	public double base;
	public double height;
	
	void setBase(int base) {this.base = base;}
	void setHeight(int height) {this.height = height;}
	
	Triangle() {
		super();
	}
	Triangle(int x, int y, double base) {
		super(x, y);
		this.base = base;
	}
	Triangle(int x, int y, double base, double height) {
		super(x, y);
		this.base = base;
		this.height = height;
	}
	public double calcArea() {
		return (base * height) / 2;
	}
	
	public String toString() {
		String str = "";
		
		str += super.toString();
		str += ", 밑변: " + String.format("%.2f", base);
		str += ", 높이: " + String.format("%.2f", height);
		str += ", 면적: " + String.format("%.2f", calcArea());
		
		return str;
	}
	
}
