public class VirtualPet {
    
    // 1. Create your attributes here (name, hunger, happiness)
    String name;
    int hunger = 5;
    int happiness = 5;


    // This is a "Constructor". It sets up the pet when it is first created!
    public VirtualPet(String petName) {
        this.name = petName;
    }

    // 2. Create your feed() method here
    public void feed() {
        // lower hunger, print message
        System.out.println("Yum! " + name + " ate a snack.");
        hunger -= 2;
    }

    // 3. Create your play() method here
    public void play(){
        System.out.println(name + " chased a ball!");
        happiness += 3;
        hunger += 1;
    }
    
    // 4. Create your checkStatus() method here
    public void checkstatus(){
        System.out.println("Your pet's name: " + name);
        System.out.println("Current hunger: " + hunger);
        System.out.println("Current happiness: " + happiness);
    }
}