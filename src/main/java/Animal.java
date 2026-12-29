public class Animal {
    void  eat() {
        System.out.println("Animal eat");
    }
    void sleep() {}
}

class Dog extends Animal {
    void bark() {
        System.out.println("Dog bark");
    }

    @Override
    void eat() {
        System.out.println("Dog eats bones");
    }
}