package uz.pdp.homework3_9;

interface MessageService {
    void sendMessage(String message);
}

class EmailService implements MessageService {
    public void sendMessage(String message) {
        System.out.println("Email yuborildi: " + message);
    }
}

class TelegramService implements MessageService {
    public void sendMessage(String message) {
        System.out.println("Telegram xabar yuborildi: " + message);
    }
}

class Notification {
    private final MessageService service;

    public Notification(MessageService service) {
        this.service = service;
    }

    public void send(String msg) {
        service.sendMessage(msg);
    }
}

public class Main {
    public static void main(String[] args) {
        Notification note1 = new Notification(new EmailService());
        note1.send("Salom, SRP haqida o'qi!");

        Notification note2 = new Notification(new TelegramService());
        note2.send("Bu DIP prinsipi misoli");
    }
}
