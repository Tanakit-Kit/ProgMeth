package Station;

import java.util.ArrayList;
import java.util.List;

import Ingredients.Noodle;
import Ingredients.Pork;
import Ingredients.Soup;
import component.Player;
import interfaces.Item;

public class Bowl {
    private List<String> ingredients = new ArrayList<>();

    private static Bowl instance = new Bowl();
    
    private boolean readyToServe;

    public static Bowl getInstance() {
        return instance;
    }

    public void addIngredient(String item) {
        ingredients.add(item);
        checkRamenComplete();
    }

    private void checkRamenComplete() {
        if (ingredients.contains("cooked noodle") &&
            ingredients.contains("cooked pork") &&
            ingredients.contains("soup")) {
            Player.getInstance().setHeldItem("ramen");
            setReadyToServe(true);
            ingredients.clear();
        }
    }

	public boolean isReadyToServe() {
		return readyToServe;
	}

	public void setReadyToServe(boolean readyToServe) {
		this.readyToServe = readyToServe;
	}

    
	
	
}