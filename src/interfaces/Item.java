package interfaces;

public abstract class Item {
	protected boolean isCooked = false;


	 public boolean isCooked() { return isCooked; }
	 public void setCooked(boolean cooked) { isCooked = cooked; }

	 public abstract String getName();


	
	

}