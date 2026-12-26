// Name: Rosemary Adjei
// Student ID: 22491154
// Question: 4-Abstraction

public class NotificationTest {
    public static void main(String[] args){
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Your order has been confirmed."));
        service.add(new EmailNotification("ama@gmail.com", "Welcome to our notification service."));
        service.add(new PushNotification("tok_123456789", "You have a new update."));
        service.add(new SmsNotification("12345", "This message has an invalid number."));
        service.add(new SmsNotification("0551234567", "A".repeat(161)));

        double totalCost = service.sendAll();
        System.out.printf("Total Notification Cost: GHS %.2f%n", totalCost);
        service.scheduleAll("2026-12-27 10:00");
    }
}
