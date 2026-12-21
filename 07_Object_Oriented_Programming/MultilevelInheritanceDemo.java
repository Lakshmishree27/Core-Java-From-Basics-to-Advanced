/*
 * Topic         : Object-Oriented Programming
 * Program       : MultilevelInheritanceDemo.java
 * Objective     : Demonstrate multilevel inheritance across a chain of three classes
 *                 (MultiAnimal -> MultiDog -> MultiPuppy).
 * Compile       : javac MultilevelInheritanceDemo.java
 * Run           : java MultilevelInheritanceDemo
 * Sample Output :
 * [Level 1 - MultiAnimal] Breathing and eating.
 * [Level 2 - MultiDog] Barking loudly.
 * [Level 3 - MultiPuppy] Playing gently.
 */

// Level 1 (Grandparent)
class MultiAnimal {
    void breatheAndEat() {
        System.out.println("[Level 1 - MultiAnimal] Breathing and eating.");
    }
}

// Level 2 (Parent)
class MultiDog extends MultiAnimal {
    void bark() {
        System.out.println("[Level 2 - MultiDog] Barking loudly.");
    }
}

// Level 3 (Child inherits from both MultiDog and MultiAnimal)
class MultiPuppy extends MultiDog {
    void play() {
        System.out.println("[Level 3 - MultiPuppy] Playing gently.");
    }
}

public class MultilevelInheritanceDemo {
    public static void main(String[] args) {
        MultiPuppy puppy = new MultiPuppy();
        puppy.breatheAndEat();
        puppy.bark();
        puppy.play();
    }
}
