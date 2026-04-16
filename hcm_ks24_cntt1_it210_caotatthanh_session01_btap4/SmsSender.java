package org.example.bai4;
@Component
@Primary
public class SmsSender implements NotificationSender {

    @Override
    public void send() {
        System.out.println("Send SMS .....");
    }
}
