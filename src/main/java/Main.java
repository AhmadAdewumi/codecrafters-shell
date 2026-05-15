import java.util.HashSet;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        // TODO: Uncomment the code below to pass the first stage
        while (true) {
            HashSet<String> builtIns = new HashSet<>();
            builtIns.add("echo");
            builtIns.add("exit");
            builtIns.add("type");

            System.out.print("$ ");

            Scanner scanner = new Scanner(System.in);
            String command = scanner.nextLine();

            if (command.equals("exit")) {
                break;
            } else if (command.startsWith("echo")) {
                System.out.println(command.substring(5));
            } else if (command.startsWith("type")) {
                if (builtIns.contains(command.substring(5))) {
                    System.out.println(command.substring(5) + " is a shell builtin");
                } else {
                    System.out.println(command.substring(5) + ": not found");
                }
            } else {
                System.out.println(command + ": command not found");
            }
        }
    }
}
