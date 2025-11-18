import java.time.LocalDateTime;
public class Actions {
	protected String name;
	protected LocalDateTime time;
	public Actions(String name, LocalDateTime time) {
		this.name=name;
		this.time=time;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public LocalDateTime getTime() {
		return time;
	}
	public void setTime(LocalDateTime time) {
		this.time = time;
	}
	
	

}
