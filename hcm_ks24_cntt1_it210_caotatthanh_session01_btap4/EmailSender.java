package org.example.bai4;
@Component
public class EmailSender implements NotificationSender {
    @Override
    public void send() {
        System.out.println("Send Email .....");
    }
}
