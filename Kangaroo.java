package oop;

public class Kangaroo extends Animal{

	private int numArms;
	
	public Kangaroo() {
		super(); //call the parent construcotr
		setNumLegs(2);
		numArms = 2;
	}
	
	public void eat() {
		super.eat();
		System.out.println("JUMOING while eating... dont' choke");
	}
	
	public void setNumArms(int numArms) {
		this.numArms = numArms;
	}
	
	public int getNumArms() {
		return numArms;
	}
}
