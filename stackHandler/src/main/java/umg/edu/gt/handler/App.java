package umg.edu.gt.handler;

public class App {

    public static void main(String[] args) {

        String valid = "(a+b) * [c-d]";
        String invalid = "([)]";

        System.out.println(valid + " -> " + SymbolValidator.validate(valid));
        System.out.println(invalid + " -> " + SymbolValidator.validate(invalid));

        if (args.length > 0) {
            System.out.println("Argumento recibido:");
            System.out.println(args[0] + " -> " + SymbolValidator.validate(args[0]));
        }
    }
}