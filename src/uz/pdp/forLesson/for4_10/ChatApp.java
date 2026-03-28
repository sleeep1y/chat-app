package uz.pdp.forLesson.for4_10;

import java.time.LocalDateTime;

public class ChatApp {
    static void main() {
        while (true) {
            IO.print("""
                    Welcome Our Platform
                    \s
                    1.Register
                    2.Login
                    exit
                    \s>>""");

            String command = IO.readln();

            switch (command) {
                case "1" -> register();
                case "2" -> login();
                case "exit" -> {
                    return;
                }
                default -> System.out.println("You entered wrong character!!!");
            }
        }
    }

    private static void register() {

        IO.print("Enter Your EmailAddress: ");
        String commandForEmail = IO.readln();
        if (Validator.isValidEmail(commandForEmail)) {
            System.out.println("Your Email is saved...");
        } else {
            System.out.println("Invalid Email");
            return;
        }

        IO.print("Enter Your password(password needs to be 8 character): ");
        String commandForPassword = IO.readln();
        if (Validator.isValidPassword(commandForPassword)) {
            System.out.println("Your password is saved...");

            Authorization auth = new Authorization(commandForEmail, commandForPassword);
            FileService.save(auth);
            System.out.println("Registration successful! Time: " + auth.getLocalDateTime());
        } else {
            System.out.println("Invalid password");
            return;
        }
    }

    private static void login() {

        IO.print("Enter Your EmailAddress: ");
        String commandForEmail = IO.readln();
        Authorization auth = FileService.read();
        if (auth.getEmail().equals(commandForEmail)) {
            System.out.println("Your Email is true");
        } else {
            System.out.println("Your email is wrong...");
            return;
        }

        IO.print("Enter Your password(Password needs to be 8 character): ");
        String commandForPassword = IO.readln();
        if (auth.getPassword().equals(commandForPassword)) {
            System.out.println("Your password is true | You can enter the chat!!!");
            chat(auth.getEmail());
        } else {
            System.out.println("Your password is wrong...");
            return;
        }
    }

    private static void chat(String email) {
        while (true) {
            IO.print(">> ");
            String massage = IO.readln();

            if (massage.equals("exit"))
                break;

            FileService.saveMassage(email, massage, LocalDateTime.now());
            System.out.println("Massage saved! (If you wanna go out write 'exit') ");

        }
    }
}
