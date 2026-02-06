package oop;

public class Hampster extends Animal{
	
	private double tailLength;
	
	public Hampster() { //default constructor
		super();  //call the parent constructor
		this.setWeight(150); //change grams the hampster weights
		tailLength = 1.5; //set default values for current class
	}
	
	public Hampster(double tailLen) {//overloaded constructor
		super();
		this.setWeight(150); //change grams for the hampster weights
		tailLength = tailLen;
	}
	
	public Hampster(double tailLen, int numEars, int nLegs, double ht, double weight, boolean hasFur, String continentFound) {
		super(numEars, nLegs, ht, weight, hasFur, continentFound); //parent overloaded constructor
		tailLength = tailLen;
	}
	
	public void setTailLength(double tl) throws NegNumException{
		if(tl <= 0) {
			throw new NegNumException(" tail length");
		}
		tailLength = tl;
	}
	
	public boolean equals(Object o) {
		if( o instanceof Hampster) {
			Hampster otherHampster = (Hampster)o;
			if(super.equals(otherHampster)) {
				if(this.tailLength == otherHampster.tailLength) {
					return true;
				}
			}
		}
		return false;
	}
	
	@Override
	public void eat() {  //add to the parent behavior by overriding the inherited method
		super.eat();  //include the parent behavior
		System.out.println("digest, nibble, digest");
	}
	
	@Override
	public void speak(String s) {
		super.speak(); //super to refer to parent class then call speak method
		System.out.println("\t SQUEAK " + s);
	}

}
