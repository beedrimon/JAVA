public class Dog extends VirtualPet{

    public Dog(String dogName){
        super(dogName);
    }

    public void bark(){
        System.out.println(name + " says: Woof! Woof!");
    }
}