
public class Config {
	int size, range, key;
	
	public Config(int size, int range, int key) {
		this.size = size;
		this.range = range;
		this.key = key;
	}
	
	public Config(int size, int range) {
		this.size = size;
		this.range = range;
	}
	
	public void setKey(int key) {this.key = key;}
	public int getKey() {return key;}
}
