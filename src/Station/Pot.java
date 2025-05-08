package Station;

import interfaces.Item;

public class Pot {
	 private Item item;
	 private int cookTime = 0;
	 private final int requiredTime;
	 
	 public Pot(int requiredTime) {
	        this.requiredTime = requiredTime;
	    }
	 
	 public void addItem(Item item) {
	        if (this.item == null) {
	            this.item = item;
	            cookTime = 0;
	        }
	    }

	    public void update() {
	        if (item != null && !item.isCooked()) {
	            cookTime++;
	            if (cookTime >= requiredTime) {
	                item.setCooked(true);
	            }
	        }
	    }

	    public Item removeItem() {
	        Item temp = item;
	        item = null;
	        cookTime = 0;
	        return temp;
	    }

	    public boolean isReady() {
	        return item != null && item.isCooked();
	    }
}
