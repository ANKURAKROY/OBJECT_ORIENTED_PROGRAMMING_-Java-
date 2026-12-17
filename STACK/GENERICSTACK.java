
import java.util.ArrayList;

class GenericStack<T> {

    private ArrayList<T> stack;

   
    public GenericStack() {
        stack = new ArrayList<>();
    }

  
    public void push(T item) {
        stack.add(item);
        System.out.println(item + " pushed into stack.");
    }

   
    public T pop() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty!");
        }

        return stack.remove(stack.size() - 1);
    }

   
    public T peek() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty!");
        }

        return stack.get(stack.size() - 1);
    }

    
    public boolean isEmpty() {
        return stack.isEmpty();
    }

    
    public int size() {
        return stack.size();
    }

   
    public void display() {
        System.out.println("Stack: " + stack);
    }
}

public class Main {

    public static void main(String[] args) {

       
        System.out.println("\n--- INTEGER STACK ---");

        GenericStack<Integer> intStack = new GenericStack<>();

        intStack.push(10);
        intStack.push(20);
        intStack.push(30);

        intStack.display();

        System.out.println("Top element: " + intStack.peek());
        System.out.println("Popped: " + intStack.pop());
        intStack.display();


       
        System.out.println("\n--- STRING STACK ---");

        GenericStack<String> stringStack = new GenericStack<>();

        stringStack.push("Java");
        stringStack.push("Python");
        stringStack.push("C++");

        stringStack.display();

        System.out.println("Top element: " + stringStack.peek());
        System.out.println("Popped: " + stringStack.pop());
        stringStack.display();


    
        System.out.println("\n--- DOUBLE STACK ---");

        GenericStack<Double> doubleStack = new GenericStack<>();

        doubleStack.push(10.5);
        doubleStack.push(20.75);
        doubleStack.push(30.25);

        doubleStack.display();


     
        System.out.println("\n--- CHARACTER STACK ---");

        GenericStack<Character> charStack = new GenericStack<>();

        charStack.push('A');
        charStack.push('B');
        charStack.push('C');

        charStack.display();


     
        System.out.println("\n--- BOOLEAN STACK ---");

        GenericStack<Boolean> boolStack = new GenericStack<>();

        boolStack.push(true);
        boolStack.push(false);

        boolStack.display();


        System.out.println("\n--- FLOAT STACK ---");

        GenericStack<Float> floatStack = new GenericStack<>();

        floatStack.push(12.5f);
        floatStack.push(25.5f);

        floatStack.display();


        System.out.println("\n--- CUSTOM OBJECT STACK ---");

        GenericStack<Student> studentStack = new GenericStack<>();

        studentStack.push(new Student(101, "Rahul"));
        studentStack.push(new Student(102, "Amit"));

        studentStack.display();

        System.out.println("Popped student: " + studentStack.pop());
    }
}


class Student {

    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Student{id=" + id + ", name='" + name + "'}";
    }
}

