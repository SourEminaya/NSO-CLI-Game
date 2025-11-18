import java.time.LocalDateTime;
public class Travel extends Actions{
	public Location location;
	private float duration;
	public Travel(String name, LocalDateTime time, Location location, float duration) {
		super(name,time);
		this.location=location;
		this.duration=duration;
	}
	public Location getLocation() {
		return location;
	}
	public void setLocation(Location location) {
		this.location = location;
	}
	public float getDuration() {
		return duration;
	}
	public void setDuration(float duration) {
		this.duration = duration;
	}
	

}
