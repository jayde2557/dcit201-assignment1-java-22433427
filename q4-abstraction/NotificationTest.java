//Jayden Baidoo | 22433427, Q4 - Abstraction

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        service.add(new SmsNotification(
                "0241234567",
                "Payment of 3300 received from BLACK SHERIF. Balance is 6000"));

        service.add(new EmailNotification(
                "jay@j.edu",
                "Your registration has been successfully completed."));

        service.add(new PushNotification(
                "tok_1234567890",
                "You have a new notification from your department."));

        service.add(new SmsNotification(
                "1234567890",
                "This message has an invalid phone number."));

        service.add(new SmsNotification(
                "0559876543",
                "Yo Kelvin. Mum sent me your number. I need to talk to you about the fees. They sent a reminder that your tuition fees must be paid before the registration deadline."));

        double totalCost = service.sendAll();

        System.out.printf("%nTotal Notification Cost: GHS %.2f%n", totalCost);

        service.scheduleAll("2027-01-05 09:00");
    }
}
