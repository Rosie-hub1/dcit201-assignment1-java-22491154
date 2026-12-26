// Name: Rosemary Adjei
// Student ID: 22491154
// Question: 4-Abstraction

public class EmailNotification extends Notification implements Schedulable{

    public EmailNotification(String recipient, String message){
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        String email = getRecipient();
        int atPosition = email.indexOf("@");

        return atPosition != -1 && email.indexOf(".", atPosition) != -1;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Email scheduled for " + dateTime;
    }
}
