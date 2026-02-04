
public class Date {
	private Integer year;
	private Integer month;
	private Integer day;
	
	public Date() {
		this(1990, 1, 1);
	}
	public Date(Integer year) {
		this.year = year;
	}
	public Date(Integer year, Integer month) {
		this(year);
	}
	public Date(Integer year, Integer month, Integer day) {
		this.year = year;
		this.month = month;
		this.day = day;
	}
	
	public void setYear(Integer y) { year = y;}
	public int getYear() {return year;}
	
	public void setMonth(Integer m) {month = m;}
	public int getMonth() {return month;}
	
	public void setDay(Integer d) {day = d;}
	public int getDay() {return day;}
	
	public String toString() {
		return (getYear() + "년 " + getMonth() + "월 " + getDay() + "일");
	}
}

