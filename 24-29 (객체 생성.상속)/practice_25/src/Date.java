
public class Date {
	private int year;
	private int month;
	private int day;
	
	public Date() {
		this(1990, 1, 1);
	}
	public Date(int year) {
		this.year = year;
	}
	public Date(int year, int month) {
		this(year, month, 0);
	}
	public Date(int year, int month, int day) {
		this.year = year;
		this.month = month;
		this.day = day;
	}
	
	public void setYear(int y) { year = y;}
	public int getYear() {return year;}
	
	public void setMonth(int m) {month = m;}
	public int getMonth() {return month;}
	
	public void setDay(int d) {day = d;}
	public int getDay() {return day;}
	
	public String toString() {
		return (getYear() + "년 " + getMonth() + "월 " + getDay() + "일");
	}
}
