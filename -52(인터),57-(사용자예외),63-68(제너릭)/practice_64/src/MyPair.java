
class MyPair<T> {
	private T first, second;
	
	public MyPair(T first, T second) {
		this.first = first;
		this.second = second;
	}
	
	T getFirst() {return first;}
	T getSecond() {return second;}
	
	void setFirst(T first) {this.first = first;}
	void setSecond(T second) {this.second = second;}
	
	public String toString() {
		String str = "";
		
		str += "만들어진 순서쌍: ";
		str += "(" + first + ", " + second +")";
		
		return str;
	}
}
