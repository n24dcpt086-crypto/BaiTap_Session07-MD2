package BaiTap_Session07;

// Lớp cha
class Animal {
    String name;
    int age;

    void makeSound() {
        System.out.println("Động vật phát ra âm thanh");
    }
}

// Lớp con Cat (theo đề: bark)
class Cat extends Animal {
    String breed;

    void bark() {
        System.out.println("Cat bark (theo đề)");
    }
}

// Lớp con Dog (theo đề: meow)
class Dog extends Animal {
    String color;

    void meow() {
        System.out.println("Dog meow (theo đề)");
    }
}
// Chạy chương trình
public class Main {
    public static void main(String[] args) {
        Cat cat = new Cat();
        cat.name = "Mimi";
        cat.age = 2;
        cat.breed = "Anh";

        cat.makeSound();
        cat.bark();

        Dog dog = new Dog();
        dog.name = "Lucky";
        dog.age = 1;
        dog.color = "Vàng";

        dog.makeSound();
        dog.meow();
    }
}