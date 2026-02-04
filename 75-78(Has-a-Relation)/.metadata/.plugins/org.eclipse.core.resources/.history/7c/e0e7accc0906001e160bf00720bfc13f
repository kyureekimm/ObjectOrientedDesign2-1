
public class Movie {
	private String title;
	private String director;
	private Date viewDay;
	
	public void setTitle(String title) {this.title = title;}
	public String getTitle() {return title;}
	
	public void setDirector(String director) {this.director = director;}
	public String getDirector() {return director;}
	
	public void setViewDay(Date viewDay) {this.viewDay = viewDay;}
	public Date getViewDay() {return viewDay;}
	
	public Movie() {
		this.title = "모름";
		this.director = "모름";
		viewDay = new Date(1999, 9, 9);
	}
	public Movie(String title, String director, Date viewDay) {
		this(title, director);
		this.viewDay = viewDay;
	}
	public Movie(String title, String director) {
		this.title = title;
		this.director = director;
		viewDay = new Date(1999, 9, 9);
	}
	
	public String toString() {
		String str = "";
		str += "제목: " + getTitle();
		str += "\n감독: " + getDirector();
		str += "\n" + viewDay.toString();
		return str;
	}
}
