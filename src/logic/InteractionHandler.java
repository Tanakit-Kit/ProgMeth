package logic;

import Station.Bowl;
import component.Player;

public class InteractionHandler {

    public static void handleInteraction(String stationType) {
        Player player = Player.getInstance();
        String held = player.getHeldItem();

        switch (stationType) {
            case "ingredient_noodle":
                if (player.isEmptyHanded()) {
                    player.setHeldItem("noodle");
                    System.out.println("Picked up noodle");
                }
                break;

            case "ingredient_pork":
                if (player.isEmptyHanded()) {
                    player.setHeldItem("pork");
                    System.out.println("Picked up pork");
                }
                break;

            case "boiling_pot":
                if ("noodle".equals(held)) {
                    player.setHeldItem("cooked noodle");
                    System.out.println("Cooked noodle");
                } else if ("pork".equals(held)) {
                    player.setHeldItem("cooked pork");
                    System.out.println("Cooked pork");
                }
                break;

            case "soup_station":
                if (player.isEmptyHanded()) {
                    player.setHeldItem("soup");
                    System.out.println("Picked up soup");
                }
                break;

            case "bowl":
                if (held != null && held.startsWith("cooked") || held.equals("soup")) {
                    Bowl.getInstance().addIngredient(held);
                    player.setHeldItem(null);
                    System.out.println("Added " + held + " to bowl");
                }
                break;

            case "serve_station":
                if ("ramen".equals(held)) {
                    GameManager.addScore(10);
                    player.setHeldItem(null);
                    System.out.println("Served ramen! Score: " + GameManager.getScore());
                }
                break;

            default:
                System.out.println("No interaction available.");
        }
    }
}