
public class HealthData<H, W> {
	private W weight;
	private H height;
	private String name;
	
	public HealthData(String name, H height, W weight) {
		this.weight = weight;
		this.height = height;
		this.name = name;
	}
	
	void setWeight(W weight) {this.weight = weight;}
	void setHeight(H height) {this.height = height;}
	void setName(String name) {this.name = name;}
	
	W getWeight() {return weight;}
	H getHeight() {return height;}
	String getName() {return name;}
	
	public String toString() {
		return ("(" +  name + ", " + height + ", " + weight + ")");
	}
}
