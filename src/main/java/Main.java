import java.io.File;
import java.util.HashSet;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        // TODO: Uncomment the code below to pass the first stage
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("$ ");

            String command = scanner.nextLine();

            if (command.equals("exit")) {
                break;
            } else if (command.startsWith("echo")) {
                System.out.println(command.substring(5));
            } else if (command.startsWith("type")) {
                System.out.println(type(command));
            } else {
                System.out.println(command + ": command not found");
            }
        }
    }

    public static String type(String command) {
        HashSet<String> builtIns = new HashSet<>();
        builtIns.add("echo");
        builtIns.add("exit");
        builtIns.add("type");

        if (command.startsWith("type")) {
            if (command.substring(5).startsWith("/")) {
                System.out.println(searchForExecutables(command.substring(5)));
            } else if (builtIns.contains(command.substring(5)) && builtIns.contains(command.substring(5))) {
                return command.substring(5) + " is a shell builtin";
            }
            else if (builtIns.contains(command.substring(5))){
                searchForExecutables(command.substring(5));
            }
            else {
                return command.substring(5) + ": not found";
            }
        }

        return command + ": not found";
    }

    private static String searchForExecutables(String filePath) {
        String pathList = System.getenv(filePath);

        String[] directories = pathList.split(File.pathSeparator);
        for (String dirPath : directories) {
            File file = new File(dirPath);
            if (file.exists() && file.canExecute()){
                return filePath + " is " + file.getAbsolutePath();
            }
        }

        return filePath + " not found";
    }
}
