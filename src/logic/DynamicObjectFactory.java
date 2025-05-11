package logic;

import container.Chiller;
import container.Sink;
import container.Stove;

public class DynamicObjectFactory {
	 public static AnimatedObject createDynamicObject(String name, DynamicObjectDetail detail) {
	        switch (detail.getName()) {
	            case "stove":
	            	System.out.println("Creating dynamic object with idName: " + name + " type: " + detail.getName());
	                return new Stove(name, detail.getFrames(), detail.getX(), detail.getY(), detail.isInteractable(), detail.isCollidable());
	            case "sink":
	            	System.out.println("Creating dynamic object with idName: " + name + " type: " + detail.getName());
	            	return new Sink(name, detail.getFrames(), detail.getX(), detail.getY(), detail.isInteractable(), detail.isCollidable());
	            case "chiller":
	            	System.out.println("Creating dynamic object with idName: " + name + " type: " + detail.getName());
	            	return new Chiller(name,detail.getFrames(),detail.getX(), detail.getY(), detail.isInteractable(), detail.isCollidable() );
	            default:
	                return new AnimatedObject(name, detail.getFrames(), detail.getX(), detail.getY(), detail.isInteractable(), detail.isCollidable());
	        }
	    }
}
