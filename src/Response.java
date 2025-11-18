import java.time.LocalDateTime;
public class Response extends Chat {
	private int resp_choice;
	public Response(int choice, LocalDateTime time, int resp_choice) {
		super(choice, time);
		this.resp_choice=resp_choice;
	}
	public Response() {
		
	}
	public void Chatresp() {
		switch(quip_choice) {
		case 1:
			switch(resp_choice) {
			case 1:
				System.out.println("P-chan: Yeah. You'd love it anyway.");
				break;
			case 2:
				System.out.println("P-Chan: No... It's not worth it.");
				break;
			case 3:
				System.out.println("P-Chan: Not sure. On other news, \nMore 4channers are watching us.");
				break;
			case 4:
				System.out.println("(P-chan left you on read.)");
			}
			break;
		case 2:
			switch(resp_choice) {
			case 1:
				System.out.println("P-chan: Yeah. I want to know how a .300BLK kicks like.");
				break;
			case 2:
				System.out.println("P-Chan: Personally prefer traveling in-country");
				break;
			case 3:
				System.out.println("P-Chan: Maybe, what do you want for dinner comes first.");
				break;
			case 4:
				System.out.println("(P-chan left you on read.)");
			}
			break;
		case 3:
			switch(resp_choice) {
			case 1:
				System.out.println("P-chan: I MISS YOU MOREEEEE! SPAM ME ALWAYS!!!");
				break;
			case 2:
				System.out.println("P-Chan: I miss you too, but maybe don't spam while I'm away...");
				break;
			case 3:
				System.out.println("P-Chan: Hey baby, you want me to grab something on my way back?");
				break;
			case 4:
				System.out.println("(P-chan left you on read.)");
			}
			break;
		case 4:
			switch(resp_choice) {
			case 1:
				System.out.println("P-chan: Alcohol and benzos. Peaceful death.");
				break;
			case 2:
				System.out.println("P-Chan: I want to marry you someday. Let's not.");
				break;
			case 3:
				System.out.println("P-Chan: I want to try out a few substances, soo, got any ideas?");
				break;
			case 4:
				System.out.println("(P-chan left you on read.)");
			}
			break;
		}
	}
	public void Ame_Chatresp() {
		switch(quip_choice) {
		case 1:
			switch(resp_choice) {
			case 1:
				System.out.println("Ame: HELL YEAHH!! I won't type YWNBAW that's too mean.");
				break;
			case 2:
				System.out.println("Ame: Fuckin' fun-police...");
				break;
			case 3:
				System.out.println("Ame: Oh yeah, they'll never know I'm one of them...");
				break;
			case 4:
				System.out.println("Ame: Guess I'll just... not.");
			}
			break;
		case 2:
			switch(resp_choice) {
			case 1:
				System.out.println("Ame: Glad we can agree! Maybe they'll let me bring it out of the range.");
				break;
			case 2:
				System.out.println("Ame: Awh, well, we can have a one-nighter at Shinjuku.");
				break;
			case 3:
				System.out.println("Ame: Ramen and soju, please.");
				break;
			case 4:
				System.out.println("Ame: So... That's a no.");
			}
			break;
		case 3:
			switch(resp_choice) {
			case 1:
				System.out.println("Ame: ALWAYS ALWAYS ALWAYSSSS");
				break;
			case 2:
				System.out.println("Ame: Okay... I love you...");
				break;
			case 3:
				System.out.println("P-Chan: You're so considerate! Ramen and soju! Like always <33");
				break;
			case 4:
				System.out.println("Ame: I miss you...");
			}
			break;
		case 4:
			switch(resp_choice) {
			case 1:
				System.out.println("Ame: We got both, so that makes things considerably easier.");
				break;
			case 2:
				System.out.println("Ame: HELL YEAH! FUCK DYING!!!");
				break;
			case 3:
				System.out.println("Ame: Fent sucks, go heroin.");
				break;
			case 4:
				System.out.println("Ame: Guess I'll kill myself alone.");
			}
			break;
		}
	}
	public int getResp_choice() {
		return resp_choice;
	}
	public void setResp_choice(int resp_choice) {
		this.resp_choice = resp_choice;
	}
	

}
