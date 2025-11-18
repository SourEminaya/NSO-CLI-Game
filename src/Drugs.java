import java.time.LocalDateTime;
public class Drugs extends Actions{
	public final String c1="Heroin";
	public final String c2="Benzodiazepines";
	public final String c3="Benadryl";
	public int type;
	public int dosage;
	private String measurement;
	public Drugs(String name, LocalDateTime time, int type, int dosage, String measurement) {
		super(name, time);
		this.type=type;
	}
	public void drugging() {
		System.out.println("The drugs taken during this session:");
		switch(type) {
		case 1:
			System.out.println(c1);
			break;
		case 2:
			System.out.println(c2);
			break;
		case 3:
			System.out.println(c3);
			break;
			default :
				System.out.println("Unspecified");
		}
		System.out.println("The dosage taken is "+ dosage + " "+measurement);
	}
	//A.N i have only known what benzos feels like
	
	
}
