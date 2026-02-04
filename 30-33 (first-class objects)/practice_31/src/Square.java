
public class Square {
	private int width;
	private int height;
	
	public void setWidth(int w) {width = w;}
	public int getWidth() {return width;}
	
	public void setHeight(int h) {height = h;}
	public int getHeight() {return height;}
	
	public int area() {
		return (getWidth() * getHeight());
	}
	public boolean isSmallerThan(Square s) {
		if (area() < s.area()) {
			return true;
		}else {
			return false;
		}
	}
	
}
