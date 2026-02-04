
public class Pair {

	private Integer x;
	private Integer y;
	
	Pair(Integer x, Integer y) {
		x.intValue();
		y.intValue();
	}
	
	public void setX(Integer x) {this.x = x;}
	public Integer getX() {return x;}
	
	public void setY(Integer y) {this.y = y;}
	public Integer getY() {return y;}
	
	public String toString() {
		String str = "";
		
		str += "(" + getX() + ", " + getY() + ")";
		return str;
	}
	
	public static Pair add(Pair a, Pair b) {
		Pair rslt = new Pair(a.x, a.y);
		
		rslt.x = a.x + b.x;
		rslt.y = a.y + b.y;
		return rslt;
	}
	public static Pair sub(Pair a, Pair b) {
		Pair rslt = new Pair(a.x, a.y);
		
		rslt.x = a.x - b.x;
		rslt.y = a.y - b.y;
		return rslt;
	}
	public static Pair mult(Pair a, Pair b) {
		Pair rslt = new Pair(a.x, a.y);
		
		rslt.x = a.x * b.x;
		rslt.y = a.y * b.y;
		return rslt;
	}
	public static Pair div(Pair a, Pair b) {
		Pair rslt = new Pair(a.x, a.y);
		
		rslt.x = a.x / b.x;
		rslt.y = a.y / b.y;
		return rslt;
	}
	
	
}
