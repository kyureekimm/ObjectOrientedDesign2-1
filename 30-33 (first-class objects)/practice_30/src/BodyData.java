
public class BodyData {
	private int weight;
	private int height;

	public void setWeight(int w) {weight = w;}
	public int getWeight() {return weight;}
	
	public void setHeight(int h) {height = h;}
	public int getHeight() {return height;}
	
	public int idealWeight() {return (height - 110);} 
	// height보다 110 작은 값을 반환
	public boolean needDiet() {
		if (getWeight() > idealWeight())
			return true;
		else
			return false;
	}// 현재의 weight가 이상적인 weight보다 크면 true, 아니면 false 반환
	
	public boolean isTallerThan(BodyData b) {
		if (getHeight() >= b.height) {
			return true;
		}else {
			return true;
		}
	}// 본 객체의 키가 매개변수 b의 키보다 크거나같으면 true, 아니면 false 반환
}
