package Interface;

public class Main2 {
    public static void main(String[] args) {
        
        Interactable[] worldObjects = new Interactable[2];

        worldObjects[0] = new Treasure();
        worldObjects[1] = new Villager();


        for(Interactable worldObject : worldObjects){
            worldObject.interact();
        }
    }
}
