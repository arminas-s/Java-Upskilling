package com.bank.app;
//Aurora alerts for the stargazers
interface MessagingFactory {
    NotificationTemplate createAlert(String message);
    NotificationTemplate createReport(String subject);
}

abstract class NotificationTemplate{
    public abstract String body();
    public abstract String channel();

    public final void send(){
        System.out.println(channel() + ": " + body());
    }
}

class EmailNotification extends NotificationTemplate {
    private final String subject;
    private final String recipient;

    public EmailNotification(String subject, String recipient) {
        this.subject = subject;
        this.recipient = recipient;
    }

    @Override
    public String body() {
        return subject + " (to: " + recipient + ")";
    }

    @Override
    public String channel() {
        return "EMAIL";
    }
}

class SmsNotification extends NotificationTemplate {
    private final String phoneNumber;
    private final String text;

    public SmsNotification(String text, String phoneNumber) {
        this.text = text;
        this.phoneNumber = phoneNumber;
    }

    @Override
    public String body() {
        return text + " (to: " + phoneNumber + ")";
    }

    @Override
    public String channel() {
        return "SMS";
    }
}

class ClubMessagingFactory implements MessagingFactory {
    @Override
    public NotificationTemplate createAlert(String message) {
        return new SmsNotification(message, "+372-555-0101");
    }

    @Override
    public NotificationTemplate createReport(String subject) {
        return new EmailNotification(subject, "club@example.org");
    }
}

class StaffMessagingFactory implements MessagingFactory {
    @Override
    public NotificationTemplate createAlert(String message) {
        return new EmailNotification("ALERT: " + message, "staff@example.org");
    }

    @Override
    public NotificationTemplate createReport(String subject) {
        return new EmailNotification(subject, "staff@example.org");
    }
}

class PressMessagingFactory implements MessagingFactory {
    @Override
    public NotificationTemplate createAlert(String message) {
        return new SmsNotification(message, "+372-555-0199");
    }

    @Override
    public NotificationTemplate createReport(String subject) {
        return new EmailNotification(subject, "news@example.org");
    }
}

public class AuroraAlerts {

    public static void sendNight(MessagingFactory factory) {
        NotificationTemplate alert = factory.createAlert("Aurora likely after 22:00");
        NotificationTemplate report = factory.createReport("Night report: aurora seen 22:40-23:15");

        alert.send();
        report.send();
    }

    public static void main(String[] args) {
        MessagingFactory clubFactory = new ClubMessagingFactory();
        MessagingFactory staffFactory = new StaffMessagingFactory();
        MessagingFactory pressFactory = new PressMessagingFactory();

        System.out.println("-- Club factory (SMS alert + email report) --");
        sendNight(clubFactory);

        System.out.println("-- Staff factory (email alert + email report) --");
        sendNight(staffFactory);

        System.out.println("BONUS:");
        System.out.println("-- Press factory (SMS alert + email report) --");
        sendNight(pressFactory);
    }
}