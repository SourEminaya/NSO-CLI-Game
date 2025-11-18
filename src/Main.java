import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
public class Main {
	public static void amePositive(Ame ame) {
		float newAmeStress=ame.getStress()-5;
		ame.setStress(newAmeStress);
		float newAmeAffection=ame.getAffection()+5;
		ame.setAffection(newAmeAffection);
		float newAmeMental=ame.getMental()-5;
		ame.setMental(newAmeMental);
	}
	public static void amePositiveDubiousAction(Ame ame) {
		
		float newAmeStress=ame.getStress()-5;
		ame.setStress(newAmeStress);
		float newAmeAffection=ame.getAffection()+10;
		ame.setAffection(newAmeAffection);
		float newAmeMental=ame.getMental()+5;
		ame.setMental(newAmeMental);
	}
	public static void ameSuperPositive(Ame ame) {
		float newAmeStress=ame.getStress()-5;
		ame.setStress(newAmeStress);
		float newAmeAffection=ame.getAffection()+10;
		ame.setAffection(newAmeAffection);
		float newAmeMental=ame.getMental()-10;
		ame.setMental(newAmeMental);
	}
	public static void ameNegative(Ame ame) {
		float newAmeStress=ame.getStress()+5;
		ame.setStress(newAmeStress);
		float newAmeAffection=ame.getAffection()-5;
		ame.setAffection(newAmeAffection);
		float newAmeMental=ame.getMental()+5;
		ame.setMental(newAmeMental);
		
	}
	public static void ameSuperNegative(Ame ame) {
		float newAmeStress=ame.getStress()-5;
		ame.setStress(newAmeStress);
		float newAmeAffection=ame.getAffection()-10;
		ame.setAffection(newAmeAffection);
		float newAmeMental=ame.getMental()+15;
		ame.setMental(newAmeMental);
	}
	
	public static void performAction(ArrayList<Actions> actions, Ame ame){
		Scanner scan= new Scanner(System.in);
		boolean createCheck=false;
		int choice;
		float dur;
		
		LocalDateTime time=LocalDateTime.now();
		String name;
		System.out.println("What would you name this activity?");
		name=scan.nextLine();
		
		
		do {
			System.out.println("What actions do you want to perform?\n1. Sleep\n2. Travel\n3. Participate in substance abuse\n4. Perform 'The Forbidden Act'");
			choice=scan.nextInt();
			scan.nextLine();
			//mostly Upcasting
			switch(choice) {
			case 1:
				amePositive(ame);
				System.out.println("How long do you wish Ame to sleep for?)");
				dur=scan.nextFloat();
				while(dur<0) {
					System.out.println("You can't turn back time, dummy.");
					dur=scan.nextFloat();
					scan.nextLine();
				}
				
				//upcasting
				Sleep newSleep= new Sleep(name, time, dur);
				Actions newActionSleep= newSleep;
				actions.add(newActionSleep);
				
				createCheck=true;
				break;
			case 2:
				amePositive(ame);
				boolean tCheck;
				do {
				System.out.println("Where would you like to travel? (1.Osaka/2.Shibuya/3.Shinjuku");
				int tChoice=scan.nextInt();
				scan.nextLine();
				System.out.println("How long would you like to travel?");
				dur= scan.nextFloat();
				scan.nextLine();
				while(dur<0) {
					System.out.println("You can't turn back time, dummy.");
					dur=scan.nextFloat();
					scan.nextLine();
				}
				switch(tChoice) {
				//upcasting
				case 1:
					Location locationO= new Osaka();
					Travel newTravelO= new Travel(name, time, locationO, dur);
					Actions newActionTravel= newTravelO;
					actions.add(newActionTravel);
					tCheck=true;
					break;
				case 2:
					Location locationShib= new Shibuya();
					Travel newTravelShib= new Travel(name, time, locationShib, dur);
					Actions newActionTravelShib= newTravelShib;
					actions.add(newActionTravelShib);
					tCheck=true;
					break;
				case 3:
					Location locationShin= new Shinjuku();
					Travel newTravelShin= new Travel(name, time, locationShin, dur);
					Actions newActionTravelShin= newTravelShin;
					actions.add(newActionTravelShin);
					tCheck=true;
					break;
				default: 
					System.out.println("Not one of the options idiot, you're pissing Ame off.");
					tCheck=false;
					continue;

				}
				}while (tCheck!=true); 
				createCheck=true;
				break;
			case 3:
				amePositiveDubiousAction(ame);
				System.out.println("What drugs do you want Ame to take?\n1. Heroin\2. Benzodiazepines\n3. Benadryl\nAny other number: Unspecified");
				int type=scan.nextInt();
				scan.nextLine();
				System.out.println("At what dosage do you want Ame to take them?");
				int dosage=scan.nextInt();
				scan.nextLine();
				while(dosage<0) {
					System.out.println("You can't remove meds, dummy.");
					dur=scan.nextFloat();
					scan.nextLine();
				}
				System.out.println("At what measurement do you want Ame to take them?");
				String measurement=scan.nextLine();
				//upcasting
				Drugs newDrugs= new Drugs(name,time,type,dosage, measurement);
				newDrugs.drugging();
				Actions newDrug= newDrugs;
				actions.add(newDrug);
				createCheck=true;
				break;
			case 4:
				ameSuperPositive(ame);
				System.out.println("How long do you wish to do the deed?");
				dur=scan.nextFloat();
				scan.nextLine();
				while(dur<0) {
					System.out.println("You can't turn back time, dummy.");
					dur=scan.nextFloat();
					scan.nextLine();
				}
				Random random= new Random();
				int quip=random.nextInt(1,4);
				Sex newFuck= new Sex(name, time, dur,quip);
				System.out.println("1 new Message:\n");
				newFuck.sex_quip();
				Actions newSex=newFuck;
				
				actions.add(newSex);
				createCheck=true;
				break;
				default:
					System.out.println("Silly.. That wasn't an option");
					createCheck=false;
					break;
				
			}
			
		}while(createCheck!=true);
	}
	public static void chatAme(ArrayList<Chat> chatHist, Ame ame) {
	Scanner sc= new Scanner(System.in);
	int quip;
	int choice;

	LocalDateTime time= LocalDateTime.now();
	Random random= new Random();
	quip= random.nextInt(1,5);
	Chat newChat= new Chat(quip, time);
	System.out.println("Initializing chat\n==========================================");
	newChat.Chatlog();
	boolean done=false;
	do {
	System.out.println("1 Encourage\n2. Discourage\n3. Distract\n4. Ignore");
	choice=sc.nextInt();
	sc.nextLine();
	switch(choice) {
	case 1:
		done=true;
		break;
	case 2:
		done=true;
		break;
	case 3:
		done=true;
		break;
	case 4:
		done=true;
		break;
		default: break;
	}
	} while(done!=true);
	//Upcasting
	Response newResponse= new Response(quip, time, choice);
	newResponse.Chatresp();
	newResponse.Ame_Chatresp();
	newChat= newResponse;
	chatHist.add(newChat);
	//Theres a problem with downcasting this format, originally we created the code below
//	Response newResponse= new Response();
//	newResponse= (Response)newChat;
//	newResponse.setResp_choice(choice);
	//Upcasting part that probably worked
//	Chat addChat= newResponse;
//	chatHist.add(addChat);
	//after more research, i discovered that you cannot create a parent class and downcast it towards a child class
	//You can create a child class, and upcast it to become a parent class, afterwards, you can downcast it back to its original class
	//seems unintuitive to me¯\_(ツ)_/¯
	
	switch(quip) {
	//dynamic (not truly dynamic)changing of stats based on choices
	case 1:
		switch(choice) {
		case 1:
			amePositiveDubiousAction(ame);
			break;
		case 2:
			ameNegative(ame);
			break;
		case 3:
			amePositive(ame);
			break;
		case 4:
			ameNegative(ame);
			break;
		}
		break;
	case 2:
		switch(choice) {
		case 1:
			ameSuperPositive(ame);
			break;
		case 2:
			amePositive(ame);
			break;
		case 3:
			amePositive(ame);
			break;
		case 4:
			ameNegative(ame);
			break;
		}
		break;
	case 3:
		switch(choice) {
		case 1:
			ameSuperPositive(ame);
			break;
		case 2:
			ameNegative(ame);
			break;
		case 3:
			amePositive(ame);
			break;
		case 4:
			ameSuperNegative(ame);
			break;
		}
		break;
	case 4:
		switch(choice) {
		case 1:
			amePositiveDubiousAction(ame);
			break;
		case 2:
			ameSuperPositive(ame);
			break;
		case 3:
			ameNegative(ame);
			break;
		case 4:
			ameSuperNegative(ame);
			break;
		}
		break;

	}
	

	
	}
	public static void viewActionHistory(ArrayList<Actions> actionHistory) {
		System.out.println("Action History\n\n\n");
		if (actionHistory!=null) {
		for (Actions i: actionHistory) {
			System.out.println("============================================");
			System.out.println("Name: "+i.getName());
			DateTimeFormatter formatAction= DateTimeFormatter.ofPattern("E, MMM dd yyyy");
			String newTime= i.getTime().format(formatAction);
			System.out.println("Time: "+newTime);
			//Downcasting
			if (i instanceof Sleep) {
				Sleep iSl= (Sleep) i;
				System.out.println("Type of Activity: Sleep\n Duration: "+iSl.getDuration());
			}
			if (i instanceof Travel) {
				Travel iT=(Travel) i;
				//DOUBLE DOWNCASTING
				if(iT.location instanceof Osaka) {
					Osaka TrO= (Osaka) iT.location;
					System.out.println("Type of Activity: Travel\nDuration: "+iT.getDuration()+"\nLocation: "+TrO.location);	
				}
				if(iT.location instanceof Shibuya) {
					Shibuya TrShib= (Shibuya) iT.location;
					System.out.println("Type of Activity: Travel\nDuration: "+iT.getDuration()+"\nLocation: "+TrShib.location);	
				}
				if(iT.location instanceof Shinjuku) {
					Shinjuku TrShin= (Shinjuku) iT.location;
					System.out.println("Type of Activity: Travel\nDuration: "+iT.getDuration()+"\nLocation: "+TrShin.location);	
				}
			}
			if (i instanceof Drugs) {
				Drugs iD= (Drugs)i;
				System.out.println("Type of Activity: Substance Abuse\n");
				iD.drugging();
			}
			if (i instanceof Sex) {
				Sex iX= (Sex)i;
				System.out.println("Type of Activity: ***\nDuration: "+iX.duration);
				iX.sex_quip();
			}
			System.out.println("============================================");
			
		}
		} else {
			System.out.println("Nothing here :>");
		}
		
	}
	public static void viewChatHistory(ArrayList<Chat> chatHistory) {
		System.out.println("Chat History\n\n\n");
		if(chatHistory!=null) {
			for (Chat i: chatHistory) {
				Response i2= (Response) i;
				System.out.println("============================================");
				DateTimeFormatter formatChat= DateTimeFormatter.ofPattern("E, MMM dd yyyy");
				String newTime= i.getTime().format(formatChat);
				System.out.println("Time: "+newTime);
				System.out.println("Initializing Chat\n------------");
				i2.Chatlog();
				i2.Chatresp();
				i2.Ame_Chatresp();
				System.out.println("------------");
				System.out.println("============================================");
			}
		}else {
			System.out.println("Nothin here:/");
		}
	}

	public static void main(String[] args) {
		System.out.println("==================================================================\r\n"
				+ "    _   _______ ____     ________    ____   _________    __  _________\r\n"
				+ "   / | / / ___// __ \\   / ____/ /   /  _/  / ____/   |  /  |/  / ____/\r\n"
				+ "  /  |/ /\\__ \\/ / / /  / /   / /    / /   / / __/ /| | / /|_/ / __/   \r\n"
				+ " / /|  /___/ / /_/ /  / /___/ /____/ /   / /_/ / ___ |/ /  / / /___   \r\n"
				+ "/_/ |_//____/\\____/   \\____/_____/___/   \\____/_/  |_/_/  /_/_____/ \r\n"
				+ "==================================================================");
		Ame ame= new Ame();
		Scanner sc = new Scanner(System.in);
		System.out.println("Welcome to Needy Streamer Overloard! Here is where your hopes and dreams go to die! (C.W: Sensitive topics such as self-harm & drug abuse)");
		int menu;
		ArrayList<Actions> actions = new ArrayList<Actions>();
		ArrayList<Chat> ameChat= new ArrayList<Chat>();
		do {
			System.out.println("Displaying Ame ;P\nStress= "+ame.getStress()+"\nAffection= "+ame.getAffection()+"\nMental Darkness= "+ame.getMental());
			System.out.println("1. Do actions\n2. Chat with Ame\n3. Look at action history\n4. Look at chat history\n5. Exit");
			menu=sc.nextInt();
			sc.nextLine();
			switch(menu) {
			case 1:
				performAction(actions, ame);
				break;
			case 2: 
				chatAme(ameChat, ame);
				break;
			case 3:
				viewActionHistory(actions);
				break;
			case 4:
				viewChatHistory(ameChat);
				break;
				
			}
			if (ame.getMental()==100 && ame.getStress()==100) {
				System.out.println("Ame killed herself due to stress.\nGame over!!!");
				menu=5;
			} else if(ame.getMental()==100 && ame.getAffection()==100) {
				System.out.println("You and Ame commited suicide together because you deluded eachother into eternal unity through death.\nGame over!!!");
				menu=5;
			}
		} while (menu!=5);
sc.close();
	}
	
}
