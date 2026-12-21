/*
 * Topic      : Advanced Java Concepts
 * Program    : ReflectionBasicsDemo.java
 * Objective  : Use the Java Reflection API (Class<?>) to inspect constructors, fields,
 *              and methods of a class at runtime, and dynamically invoke a method.
 * Compile    : javac ReflectionBasicsDemo.java
 * Run        : java ReflectionBasicsDemo
 * Sample Output:
 * === Reflection API Basics Demo ===
 * Class name       : RbPerson
 * Declared Fields  : [name, age]
 * Constructors     : [RbPerson(String, int)]
 * Declared Methods : [getAge, greet]
 * Dynamic invoke   : Hello, I am Aarav (age 21)!
 */

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

// Target class to inspect via Reflection
class RbPerson {
    private String name;
    private int age;

    public RbPerson(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    public String greet(String prefix) {
        return prefix + ", I am " + name + " (age " + age + ")!";
    }
}

public class ReflectionBasicsDemo {
    public static void main(String[] args) throws Exception {
        System.out.println("=== Reflection API Basics Demo ===");

        // Obtain the Class<?> metadata object
        Class<?> clazz = RbPerson.class;
        System.out.println("Class name       : " + clazz.getSimpleName());

        // Inspect declared fields
        List<String> fieldNames = new ArrayList<String>();
        for (Field field : clazz.getDeclaredFields()) {
            fieldNames.add(field.getName());
        }
        System.out.println("Declared Fields  : " + fieldNames);

        // Inspect declared constructors
        Constructor<?>[] constructors = clazz.getDeclaredConstructors();
        System.out.print("Constructors     : [");
        for (int i = 0; i < constructors.length; i++) {
            if (i > 0) {
                System.out.print(", ");
            }
            Class<?>[] params = constructors[i].getParameterTypes();
            String[] paramNames = new String[params.length];
            for (int j = 0; j < params.length; j++) {
                paramNames[j] = params[j].getSimpleName();
            }
            System.out.print(clazz.getSimpleName() + "(" + String.join(", ", Arrays.asList(paramNames)) + ")");
        }
        System.out.println("]");

        // Inspect declared methods (sorted for deterministic output)
        List<String> methodNames = new ArrayList<String>();
        for (Method method : clazz.getDeclaredMethods()) {
            methodNames.add(method.getName());
        }
        Collections.sort(methodNames);
        System.out.println("Declared Methods : " + methodNames);

        // Instantiate object dynamically using reflection
        Constructor<?> constructor = clazz.getConstructor(String.class, int.class);
        Object personInstance = constructor.newInstance("Aarav", 21);

        // Look up and invoke greet(String) dynamically
        Method greetMethod = clazz.getMethod("greet", String.class);
        Object result = greetMethod.invoke(personInstance, "Hello");
        System.out.println("Dynamic invoke   : " + result);
    }
}
