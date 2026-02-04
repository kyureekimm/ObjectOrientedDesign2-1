
public class Triangle extends Shape{
	public double base;
	public double height;
	
	Triangle() {
		super();
		this.base = 0;
		this.height = 0;
	}
	Triangle(double base) {
		super();
		this.base = base;
		this.height = 0;
	}
	Triangle(double base, double height) {
		super();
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
