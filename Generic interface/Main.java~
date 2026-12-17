import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("       GENERIC STACK PROGRAM");
        System.out.println("================================");

        System.out.println("\nSelect the data type:");
        System.out.println("1. Integer");
        System.out.println("2. String");
        System.out.println("3. Double");
        System.out.println("4. Float");
        System.out.println("5. Long");
        System.out.println("6. Character");
        System.out.println("7. Boolean");

        System.out.print("\nEnter your choice: ");

        int choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {

            case 1:
                performOperations(sc, new GenericStack<Integer>(), "Integer");
                break;

            case 2:
                performOperations(sc, new GenericStack<String>(), "String");
                break;

            case 3:
                performOperations(sc, new GenericStack<Double>(), "Double");
                break;

            case 4:
                performOperations(sc, new GenericStack<Float>(), "Float");
                break;

            case 5:
                performOperations(sc, new GenericStack<Long>(), "Long");
                break;

            case 6:
                performOperations(sc, new GenericStack<Character>(), "Character");
                break;

            case 7:
                performOperations(sc, new GenericStack<Boolean>(), "Boolean");
                break;

            default:
                System.out.println("Invalid choice!");
        }

        sc.close();
    }

    public static <T> void performOperations(
            Scanner sc, StackInterface<T> stack, String type) {

        int option;

        do {

            System.out.println("\n================================");
            System.out.println("       " + type + " STACK MENU");
            System.out.println("================================");

            System.out.println("1. Push");
            System.out.println("2. Pop");
            System.out.println("3. Peek");
            System.out.println("4. Display");
            System.out.println("5. Check if Empty");
            System.out.println("6. Stack Size");
            System.out.println("7. Exit");

            System.out.print("\nEnter your operation: ");

            option = sc.nextInt();
            sc.nextLine();

            try {

                switch (option) {

                    case 1:

                        System.out.print("Enter element to push: ");

                        String input = sc.nextLine();

                        T value = convertInput(input, type);

                        stack.push(value);

                        break;

                    case 2:

                        System.out.println(
                            "Popped element: " + stack.pop()
                        );

                        break;

                    case 3:

                        System.out.println(
                            "Top element: " + stack.peek()
                        );

                        break;

                    case 4:

                        stack.display();

                        break;

                    case 5:

                        System.out.println(
                            stack.isEmpty()
                            ? "Stack is empty."
                            : "Stack is not empty."
                        );

                        break;

                    case 6:

                        System.out.println(
                            "Stack size: " + stack.size()
                        );

                        break;

                    case 7:

                        System.out.println("Exiting program...");

                        break;

                    default:

                        System.out.println("Invalid operation!");
                }

            } catch (Exception e) {

                System.out.println("Error: " + e.getMessage());
            }

        } while (option != 7);
    }

    @SuppressWarnings("unchecked")
    public static <T> T convertInput(String input, String type) {

        Object value;

        switch (type) {

            case "Integer":
                value = Integer.parseInt(input);
                break;

            case "String":
                value = input;
                break;

            case "Double":
                value = Double.parseDouble(input);
                break;

            case "Float":
                value = Float.parseFloat(input);
                break;

            case "Long":
                value = Long.parseLong(input);
                break;

            case "Character":

                if (input.length() != 1) {
                    throw new IllegalArgumentException(
                        "Enter exactly one character!"
                    );
                }

                value = input.charAt(0);
                break;

            case "Boolean":

                if (!input.equalsIgnoreCase("true") &&
                    !input.equalsIgnoreCase("false")) {

                    throw new IllegalArgumentException(
                        "Enter true or false!"
                    );
                }

                value = Boolean.parseBoolean(input);
                break;

            default:

                throw new IllegalArgumentException(
                    "Unsupported data type!"
                );
        }

        return (T) value;
    }
}

