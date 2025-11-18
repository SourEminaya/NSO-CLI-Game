import java.time.LocalDateTime;
public class Sex extends Actions{
	public float duration;
	private int quip;
	public Sex(String name, LocalDateTime time, float duration, int quip) {
		super(name,time);
		this.duration=duration;
		this.quip=quip;
	}
	public void sex_quip() {
		if (duration<=2) {
			switch(quip){
			case 1:
				System.out.println("Ame: That was really nice~");
				break;
			case 2:
				System.out.println("Ame: I love you even more!~");
				break;
			case 3:
				System.out.println("Ame: You remembered from last time.... ily <33333");
				break;
			}
		} else {
			switch(quip) {
			case 1:
				System.out.println("Ame: That was TOO long... My back hurts...");
				break;
			case 2:
				System.out.println("Ame: I'm never going that long again... <333");
				break;
			case 3:
				System.out.println("Ame: ilyilyilyilyilyilyilyilyilyilyilyilyilyilyilyilyilyilyilyilyilyilyilyily");
				break;
			
			}
		}
	}

}
