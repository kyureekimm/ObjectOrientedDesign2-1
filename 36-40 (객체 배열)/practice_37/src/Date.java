
public class Date {
	private int year;
	private int month;
	private int day;
	
	public void setYear(int y) { year = y;}
	public int getYear() {return year;}
	
	public void setMonth(int m) {month = m;}
	public int getMonth() {return month;}
	
	public void setDay(int d) {day = d;}
	public int getDay() {return day;}
	
	
	public String toString() {
		return (getYear() + "년 " + getMonth() + "월 " + getDay() + "일");
	}
	
	public Date() {
		this(1990, 1, 1);
	}
	public Date(int year) {
		this(year, 0);
	}
	public Date(int year, int month) {
		this(year, month, 1);
	}
	public Date(int year, int month, int day) {
		this.year = year;
		this.month = month;
		this.day = day;
	}
	
	protected boolean isReap() {
		if (getYear() % 4 == 0 && getYear() % 100 != 0 || getYear() % 400 == 0) {
			return true;
		}
		else 
			return false;
	}
	public String testReapYears() {
		String rslt = "";
		
		if (isReap()) {
			rslt = (year + "년은 윤년입니다.");
		}
		else {
			rslt = (year + "년은 윤년이 아닙니다.");
		}
		return rslt;
	}
	
	public String printWestern() {
		String[] engMonth = {"January", "February", "March", "April", "May",
				"june", "July", "August", "September", "October", 
				"November","December"};
		String str = "";
		
		str += engMonth[month - 1] + " " + day + ", " + year;
		
		return str;
	}
	
	public static int compareDate(Date x, Date y) {
		if (x.getYear() < y.getYear()) {
			return -1;
		}
		else if (x.getYear() > y.getYear()){
			return 1;
		}
		else {
			if (x.getMonth() < y.getMonth()) {
				return -1;
			} else if (x.getYear() > y.getYear()) {
				return 1;
			}
			else {
				if (x.getDay() < y.getDay()) {
					return -1;
				}
				else if (x.getDay() > y.getDay()) {
					return 1;
				}
				return 0;
			}
		}
		
	}
}
