package oop;

public class Animal<T> implements Survivor, Communicator, Comparable<T>{
	
	//instance variables, member variables, attributes
	private static int numOfAnimals = 0;
	private int animalNum;
	private int numLegs;
	private int numEars;
	private double height;
	private double weight;
	private boolean hasFur;
	private String continentFound;
	private Face face;//use our Face class
	
	public Animal() { //default constructor
		numLegs = 4;
		numEars = 2;
		height = 0; //0.0
		weight = 0; //0.0
		hasFur = true;
		continentFound = "TBD";
		face = new Face();
		numOfAnimals++;
		animalNum = numOfAnimals;
	}
	
	public Animal(String continentFound) { //overloaded constructor
		this();//call this class's constructor to assign default values
		this.continentFound = continentFound;
	}
	
	public Animal(int numEars, int nLegs) {//overloaded constructor
		this(); //call default constructor
		this.numEars = numEars;
		numLegs = nLegs;
	}
	
	public Animal(double height, double weight) {
		this();//call default constructor
		this.height = height;
		this.weight = weight;
	}
	
	public Animal(int numEars, int nLegs, double ht, double weight, boolean hasFur, String continentFound) { //overloaded constructor
		this.numEars = numEars;
		numLegs = nLegs;//notice I don't have to use this for the current example.
		height = ht;
		this.weight = weight; //notice I must use this to resolve ambiguous naming
		this.hasFur = hasFur;
		this.continentFound = continentFound;
		face = new Face(); //create an instance of a Face for our Animal... notice OI am not taking it in...more complex will work on later 
	}
	
	//can have overloaded constructor with Face also being passed in
	@Override
	public boolean equals(Object o) {
		if(o instanceof Animal) {//check that o is an Animal
			Animal otherAnimal = (Animal) o; //cast to Animal to be able to check attributes
			if(this.numEars == otherAnimal.numEars) {
				if(this.numLegs == otherAnimal.numLegs) {
					if(this.height == otherAnimal.height) {
						if(this.weight == otherAnimal.weight) {
							if(this.hasFur == otherAnimal.hasFur) {
								if(this.continentFound.equalsIgnoreCase(otherAnimal.continentFound)) {
									return true; //all matched up for equality...return true
								}
							}
						}
					}
				}
			}
		}
		return false;
	}
	
//	@Override
//	public int compareTo(T o) {
//		if(o instanceof Animal) {
//			Animal<?> otherAnimal = (Animal<?>) o; //cast to Animal to be able to check attributes
//			if(this.height < otherAnimal.height) {
//				return -1; // this animal is shorter than the other
//			}
//			else if(this.height > otherAnimal.height) {
//				return 1; // this animal is taller than the other
//			}
//			else {
//				return 0; //same height
//			}
//		}
//		return -1; //our's is always lesser if the other isn't even an Animal
//	}
	
	public int compareTo(Object o) {
		if(o instanceof Animal) {
			Animal otherAnimal = (Animal) o; //cast to Animal to be able to check attributes
			if(this.height < otherAnimal.height) {
				return -1; //this animal is shorter than the other
			}
			else if(this.height > otherAnimal.height) {
				return 1; //this animal taller than the other
			}
			else {
				return 0; //same height
			}
		}
		return -1;//our's is always lesser if the other isn't even an Animal
	}
	
//	@Override
//	public boolean equals(Object o) {
//		if(o instanceof Animal) {//check that o is an Animal
//			Animal otherAnimal = (Animal) o; //cast to Animal to be able to check attributes
//			if((this.numEars == otherAnimal.numEars) && (this.numLegs == otherAnimal.numLegs) &&
//					(this.height == otherAnimal.height) && (this.weight == otherAnimal.weight) &&
//					(this.hasFur == otherAnimal.hasFur) &&
//					(this.continentFound.equalsIgnoreCase(otherAnimal.continentFound))) {
//				return true;
//			}
//		}
//		return false; //not an instance of animal, or a mismatch.. return false
//	}
	
	//toString method lovely for avoiding retyping nonsense to find info about your object
	@Override
	public String toString() {
		String s = "\nAnimal:\tEars: "+ numEars +
				     "\tLegs: " + numLegs +
				     "\tHeight: " + height +
				     "\tWeight: " + weight +
				     "\tContinent: " + continentFound + ", ";
		//also include the boolean
		if(hasFur) {
			s += " has fur";
		}
		else{
			s += " does not have fur";
		}
		//also include the face
		s+= face; // face.toString();
		return s;
		}
	
	public void eat() {
		System.out.print("\nChomp Chomp ");
	}
	
	public void eat(String s) { //overloaded eat method
		//eat(); //call the generic eat
		System.out.print("\t I like to eat " + s); //customize it with my String
	}
	
	public void setHeight(double ht) {
		if(ht > 0) { //only set positive height
			height = ht;
		}
	}
	
	public double getHeight() {
		return height;
	}
	
	public static void setNumOfAnimals(int numOfAnimals) {
		Animal.numOfAnimals = numOfAnimals;
	}
	
	public static int getNumOfAnimals() {
		return numOfAnimals;
	}
	
	public void setNumEars(int numEars) {
		this.numEars = numEars;
	}
	
	public int getNumEars() {
		return numEars;
	}
	
	public void setNumLegs(int numLegs) {
		if(numLegs > 0) {
			this.numLegs = numLegs;
		}
	}
	
	public int getNumLegs() {
		return numLegs;
	}
	
	public void setWeight(double weight) {
		this.weight = weight;
	}
	
	public double getWeight() {
		return weight;
	}
	
	public void setHasFur(boolean hasFur) {
		this.hasFur = hasFur;
	}
	
	public boolean getHasFur() {
		return hasFur;
	}
	
	public void setContinentFound(String continentFound) {
		this.continentFound = continentFound;
	}
	
	public String getContinentFound() {
		return continentFound;
	}
	
	public void setFace(Face face) {
		this.face = face;
	}
	
	public Face getFace() {
		return face;
	}
	
	@Override
	public void sleep() {
		System.out.println("ZZZ ZZZ");
	}
	
	@Override
	public void drink() {
		System.out.println("Gulp Gulp");
	}
	
	@Override
	public void speak() {
		System.out.println("I AM SPEAKING as an Animal");
	}
	
	@Override
	public void speak(String s) {
		
	}
	
}
