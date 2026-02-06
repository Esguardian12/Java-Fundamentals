package oop;

public class GuineaPig extends Animal{
	
	double tailLength;
	
	public GuineaPig() {
		super(); //call parent default constructor
		//setHeight(15.2);  //practice inherited parent method
		tailLength = 1.5;
	}
	
	public GuineaPig(double tailLength) {
		super();
//		setHeight(15.2);
		this.tailLength = tailLength;
	}

	public GuineaPig(int nLegs, int numEars, double height, double wt, boolean hasFur, String continentFound, double tailLength) {
		super(nLegs, numEars, height, wt, hasFur, continentFound);
		this.tailLength = tailLength;
	}
	
	@Override
	public boolean equals(Object o) {
		if(o instanceof GuineaPig) {
			GuineaPig otherGP = (GuineaPig)o;
			if(super.equals(otherGP)) {
				if(this.tailLength == otherGP.tailLength) {
					return true;
				}
			}
		}
		return false;
	}
	
	public void eat() {
		super.eat(); //call the parent eat method
		System.out.println("Oink Oink");
	}
	
	public void setTailLength(double tL) throws NegNumException{
		if(tL < 0) {
			throw new NegNumException("Tail Length");
		}
		tailLength = tL;
	}
	
	public double getTailLength() {
		return tailLength;
	}
	
	@Override
	public String toString() {
		String s = super.toString() + "\n\tGuinea Pig: \tTail Length: " + tailLength;
		return s;
	}
	
	@Override
	public void speak() {
		System.out.println("SQUEEOINK");
	}
}
