
public class Triangle extends Shape implements Drawable{
	public void draw() {
		System.out.print("삼각형, ");
		System.out.println(toString());
	}
	
	public void move(int dx, int dy) {
	      super.move(dx, dy);
	   }


	public double base;
	public double height;
	
	void setBase(double base) {this.base = base;}
	void setHeight(double height) {this.height = height;}
	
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
	
	@Override
	public double calcArea() {
		return (base * height) / 2;
	}
	
	@Override
	public String toString() {
		String str = "";
		
		
		str += ": 삼각형, 중심좌효: (" + getX() + ", " + getY();
		str += ", 밑변: " + String.format("%.2f", base);
		str += ", 높이: " + String.format("%.2f", height);
		str += ", 면적: " + String.format("%.2f", calcArea());
		
		return str;
	}
}
