package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;

	private Collectible[] inventory = new Collectible[INITIAL_CAPACITY];
	private int stored = 0;
	// TODO: add the fields:
	//       - an array of Collectibles (it may be larger than the number of items actually stored)
	//       - an int that counts how many items are actually stored

	public NaiveInventory() {
		inventory = new Collectible[INITIAL_CAPACITY];
		stored = 0;
		// TODO: implement
	}

	@Override
	public void collect(Collectible collectible) {
		if(stored == inventory.length){
			Collectible[] temp = new Collectible[inventory.length * 2];
			for(int i = 0; i < inventory.length; i++){
				temp[i] = inventory[i];
			}
			inventory = temp;
		}
		inventory[stored] = collectible;
		stored++;
	}

	@Override
	public float getTotalWeight() {
		float sum = 0;
		for(int i = 0; i < stored; i ++){
			sum+= inventory[i].getWeight();
		}
		return sum;
	}

	@Override
	public int getCurrentCount() {
		return stored;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return inventory;
	}
}
