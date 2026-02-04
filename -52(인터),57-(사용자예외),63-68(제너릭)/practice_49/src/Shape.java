
public class Shape implements Movable {

	public void move(int dx, int dy) {
		setX(getX() + dx);
		setY(getY() + dy);
		
	}
	
	public int x;
	public int y;
	
	void setX(int x) {this.x = x;}
	int getX() {return x;}
	void setY(int y) {this.y = y;}
	int getY() {return y;}
	Shape() {
		this(0, 0);
	}
	Shape(int x, int y) {
		this.x = x;
		this.y = y;
	}
	public double calcArea() {
		
		return -1;
	}
	public String toString() {
		String str = "";
		
		str += "중심좌표: (" + getX() +", " + getY() +")"; 
		return str;
	}
}
