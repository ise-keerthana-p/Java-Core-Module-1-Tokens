public class Tokens {

    public static void main(String[] args) {

        // KEYWORDS
        System.out.println("Java Keywords Example");

        // IDENTIFIERS
        int studentAge = 21;
        System.out.println("Identifier Example: " + studentAge);

        // NUMBER LITERALS
        int intValue = 100;
        double doubleValue = 99.99;
        float floatValue = 45.5f;
        long longValue = 9876543210L;
        short shortValue = 123;
        byte byteValue = 10;

        System.out.println("Int Literal: " + intValue);
        System.out.println("Double Literal: " + doubleValue);
        System.out.println("Float Literal: " + floatValue);
        System.out.println("Long Literal: " + longValue);
        System.out.println("Short Literal: " + shortValue);
        System.out.println("Byte Literal: " + byteValue);

        // DECIMAL LITERAL

        double price = 199.99;
        System.out.println("Decimal Literal: " + price);

        // STRING LITERAL
        String name = "Keerthana";
        System.out.println("String Literal: " + name);

        // CHARACTER LITERAL
        char grade = 'A';
        System.out.println("Character Literal: " + grade);

        // BOOLEAN LITERAL
        boolean isJavaEasy = true;
        System.out.println("Boolean Literal: " + isJavaEasy);

        // OPERATORS
        int a = 10;
        int b = 5;

        System.out.println("Addition Operator: " + (a + b));
        System.out.println("Subtraction Operator: " + (a - b));
        System.out.println("Multiplication Operator: " + (a * b));
        System.out.println("Division Operator: " + (a / b));
    }
}