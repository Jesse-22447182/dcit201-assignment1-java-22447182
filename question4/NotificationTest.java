public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();


        service.add(new SmsNotification("0241234567", "Lab 2 starts at 10am."));

        String longSms = "Reminder: Please submit DCIT 201 Assignment 1 on Sakai before the deadline. "
            + "Make sure your public GitHub repository link, README.md, and all four question folders are included.";
        service.add(new SmsNotification("0209876543", longSms));


        service.add(new EmailNotification("student@ug.edu.gh", "Timetable update for Semester 1."));


        service.add(new PushNotification("tok_98a7b6c5d4e3", "New announcement from HOD."));


        service.add(new EmailNotification("not-an-email", "This should fail validation."));

        double totalCost = service.sendAll();
        System.out.printf("%nTotal cost of valid notifications: GHS %.2f%n%n", totalCost);

        service.scheduleAll("2026-12-30 08:00");
    }
}