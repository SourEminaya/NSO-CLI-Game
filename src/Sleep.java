import java.time.LocalDateTime;
public class Sleep extends Actions{
	private float duration;
	public Sleep(String name, LocalDateTime time, float duration) {
		super(name,time);
		this.duration=duration;
	}
	public float getDuration() {
		return duration;
	}
	public void setDuration(float duration) {
		this.duration = duration;
	}
	

}
