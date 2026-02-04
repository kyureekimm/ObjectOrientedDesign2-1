
public class Date {
	private int year;
	private int month;
	private int day;
	
	public void setYear(int year) {this.year = year;}
	public int getYear() {return year;}
	
	public void setMonth(int month) {this.month = month;}
	public int getMonth() {return month;}
	
	public void setDay(int day) {this.day = day;}
	public int getDay() {return day;}
	
	public String toString() {
		String str = "";
		str += + getYear() + "년 " + getMonth() + "월 " + getDay() + "일";
		return str;
	}
	
	public Date() {
		this(0, 0, 0);
	}
	
	public Date(int year, int month, int day) {
		this.year = year;
		this.month = month;
		this.day = day;
	}
	
	//x : 1, y:-1, 같으면 0
	public int compareDate(Date x, Date y) {
		if (x.getYear() < y.getYear()) {return -1;}
		else if (x.getYear() > y.getYear()) {return 1;}
		else {
			if (x.getMonth() < y.getMonth()) {return -1;}
			else if (x.getMonth() > y.getMonth()) {return 1;}
			else {
				if (x.getDay() < y.getDay()) {return -1;}
				else if (x.getDay() > y.getDay()) {return 1;}
				else {return 0;}
			}
		}
	}
}

