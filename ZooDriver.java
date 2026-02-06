package oop;

public class ZooDriver {

	public static void main(String[] args) {
		Animal a1 = new Animal();
		Animal a2 = new Animal();
		Animal a3 = new Animal("North America");
		Animal a4 = new Animal(8, 2, 175, 70, true,"Europe");
		GuineaPig charlotte = new GuineaPig();
		GuineaPig charlie = new GuineaPig();
		GuineaPig bananas = new GuineaPig(3, 1, 17, 2.5, true, "Asia", 0.35);
		Kangaroo joey = new Kangaroo();
		Dog fido = new Dog();
		
//		try {
//			charlotte.setTailLength(-4);
//		} catch (NegNumException e) {
//			//System.err.println(e.Message());
//			e.printStackTrace();
//		}
		/*
		 * a1.eat();
		 * a2.eat();
		 * charlotte.eat();
		 * joey.est();
		 * charlotte.speak();
		 */
		
		Animal [] animals = {a1, a2, a3, charlotte, charlie, joey};  //new Animal[7];
		for(int i=0; i < animals.length; i++) {
			animals[i].speak();
		}
		
		/*
		 * System.out.println("The num of animals is " + Animal.getNumOfAnimals());
		   System.out.println("The num is" + a1.getAnimalNum());
		   System.out.println("The num is" + a2.getAnimalNum());
		   System.out.println("The num is" + charlie.getAnimalNum());
		   System.out.println("The num is" + charlotte.getAnimalNum());
		   System.out.println("The num is" + a3.getAnimalNum());
		 */
		
		/* 
		a1.setNumLegs(8);
		a1.setHasFur(false);
		charlotte.setContinentFound("South America");
		charlotte.setWeight(100);
		a2.setHeight(75);
		*/
		
		System.out.println("\ncharlotte " + charlotte.toString());
		System.out.println("\ncharlie " + charlie.toString());
		System.out.println("\n\nEQUALITY CHECK BEFORE, 2 Guinea Pig: " + charlotte.equals(charlie));
		System.out.println("\n\nCOMPARISON CHECK BEFORE, 2 Guinea Pig: " + charlotte.compareTo(charlie));
		//do changes her
		charlotte.setHeight(500);
//		charlotte.setTailLength(0.3);
		
		System.out.println("\na3 " + a3.toString());
		System.out.println("\na4 " + a4.toString());
		System.out.println("\nbananas " + bananas.toString());
		System.out.println("\ncharlotte " + charlotte.toString());

		System.out.println("A1: Ears:" + a1.getNumEars() +
				           " Legs: " + a1.getNumLegs() +
				           " Height: " + a1.getHeight() +
				           " Weight: " + a1.getWeight() + 
				           " Continent: " + a1.getContinentFound());
		
		System.out.println("A2: Ears:" + a2.getNumEars() +
				           " Legs: " + a2.getNumLegs() +
				           " Height " + a2.getHeight() +
				           " Weight " + a2.getHeight() +
				           " Continent: " + a2.getContinentFound());
		
		System.out.println("================");
		System.out.println("Before alias: ");
		System.out.println("A1 " + a1);
		System.out.println("----------------");
		System.out.println("A2 " + a2);
		
		a1 = a2; //assign a2's address to a1
		System.out.println("After alias: ");
		System.out.println("A1 " + a1);
		System.out.println("----------------");
		System.out.println("A2 " + a2);
		if(a1 == a2) {
			System.out.println("MATCH");
		}
		else {
			System.out.println("NO MATCH");
		}
		
	}

}
