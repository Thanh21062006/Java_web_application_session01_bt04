package org.example.bai4;

// Cách 1: Constructor Injection (chuẩn nhất)
@Service
public class NotificationService {

    private final NotificationSender notificationSender;

    public NotificationService(NotificationSender iNotificationService) {
        this.notificationSender = iNotificationService;
    }

    public void send() {
        try {
            notificationSender.send();
        } catch (Exception e) {
            System.out.println("Lỗi gửi thông báo, bỏ qua...");
        }
    }
}

// Cách 2: Field Injection
//@Service
//@Service
//public class NotificationService {
//
//    @Autowired
//    private NotificationSender notificationSender;
//
//    public void send() {
//        notificationSender.send();
//    }
//}
