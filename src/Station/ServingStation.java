package Station;

import logic.GameManager;

public class ServingStation {
    public static void serve(Bowl bowl) {
        if (bowl.isReadyToServe()) {
            GameManager.addScore(10);
            System.out.println("Ramen served! Score increased.");
        } else {
            System.out.println("Ramen is not ready!");
        }
    }
}