import java.time.LocalDateTime;
public class Chat {
	protected int quip_choice;
	protected LocalDateTime time;
	public Chat(int choice, LocalDateTime time) {
		this.time=time;
		this.quip_choice=choice;
	}
	public Chat() {
		
	}
	public void Chatlog() {
		switch(quip_choice) {
		case 1:
			System.out.println("Ame: Some 4troon said i was transition goals,\nshould i tell her to find a better model and overdose or not?");
			break;
		case 2:
			System.out.println("Ame: We should go abroad some day,\ni feel like renting out a gun and shooting [INSERT MAINSTREAM VTUBER].");
			break;
		case 3:
			System.out.println("Ame: I MISS YOUUUUUUUU I MISS YOU I MISS YOU I MISS YOU I MISSYOU I MISSYOU I MISSYOU \nIMISSYOU I MISS YOU I MISS YOU I MISS YOU");
			break;
		case 4:System.out.println("Ame: What would be the ideal suicide plan for us p-chan?\nI was thinking a roof.");
		default: 
			break;
			
		}
	}
	public int getQuip_choice() {
		return quip_choice;
	}
	public void setQuip_choice(int quip_choice) {
		this.quip_choice = quip_choice;
	}
	public LocalDateTime getTime() {
		return time;
	}
	public void setTime(LocalDateTime time) {
		this.time = time;
	}
	

}
