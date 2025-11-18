
public class Ame {
	private float stress;
	private float mental;
	private float affection;
	public Ame() {
		this.stress=0;
		this.mental=20;
		this.affection=40;
		System.out.println("Initializing Ame-chan! >w<");
	}
	public float getStress() {
		return stress;
	}
	public void setStress(float stress) {
		this.stress = stress;
		if (this.stress>100)this.stress=100;
		if (this.stress<0)this.stress=0;
	}
	public float getMental() {
		return mental;
	}
	public void setMental(float mental) {
		this.mental = mental;
		if(this.mental>100)this.mental=100;
		if (this.mental<0)this.mental=0;
	}
	public float getAffection() {
		return affection;
	}
	public void setAffection(float affection) {
		this.affection = affection;
		if(this.affection>100)this.affection=100;
		if (this.affection<0)this.affection=0;
	}
	

}
