// Name: Ayitey Joseph Nartey | Student ID:22475425| Question:

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Lectures start on Monday."));
        service.add(new SmsNotification("0209876543", "A".repeat(170)));
        service.add(new SmsNotification("12345", "This number is invalid."));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Your results are now available on the portal."));
        service.add(new PushNotification("tok_abc12345", "New notice from the faculty."));

        double total = service.sendAll();
        System.out.println("Total cost: GHS " + String.format("%.2f", total));

        service.scheduleAll("2027-01-15 08:00");
    }
}
