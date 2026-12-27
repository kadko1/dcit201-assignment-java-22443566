// Name: Kwaku Opoku Adomako
// Student ID: 22443566
// Question 4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        // repeat(5) builds a message longer than 160 characters
        String longMessage = "Reminder: DCIT 201 lab is on Friday. ".repeat(5);

        service.add(new SmsNotification("0241234567", "Class is cancelled today."));
        service.add(new SmsNotification("0209876543", longMessage));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Your results are ready."));
        service.add(new PushNotification("tok_abc123456", "New notice posted."));
        service.add(new SmsNotification("12345", "This one should fail."));
        service.add(new EmailNotification("kofi.example@com", "This one should fail."));
        service.add(new PushNotification("tok_123", "This one should fail."));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);

        service.scheduleAll("2027-01-15 09:00");
    }
}