
interface Transport {
    void deliver();
}

abstract class Animal {
    abstract void sound();
}

class Tiger extends Animal {

    void sound() {
        System.out.println("Tiger roars!");
    }
}

class Camel extends Animal implements Transport {

    void sound() {
        System.out.println("Camel grunts!");
    }

    public void deliver() {
        System.out.println("Camel is delivering goods!");
    }
}

class Deer extends Animal {

    void sound() {
        System.out.println("Deer bleats!");
    }
}

class Donkey extends Animal implements Transport {

    void sound() {
        System.out.println("Donkey brays!");
    }

    public void deliver() {
        System.out.println("Donkey is delivering goods!");
    }
}

public class AnimalTransportTest {
    public static void main(String[] args) {
        Animal[] animals = new Animal[4];

        animals[0] = new Tiger();
        animals[1] = new Camel();
        animals[2] = new Deer();
        animals[3] = new Donkey();

        for (Animal animal : animals) {
            animal.sound(); 
            if (animal instanceof Transport) {
                ((Transport) animal).deliver(); 
            }
        }
    }
}