import java.util.List;
public class hw4 {
//    public class EmailSender
//    {
//        public void SendEmail(string message)
//        {
//            Console.WriteLine("Email sent: " + message);
//        }
//    }
//
//    public class SmsSender
//    {
//        public void SendSms(string message)
//        {
//            Console.WriteLine("SMS sent: " + message);
//        }
//    }
//
//    public class NotificationService
//    {
//        private EmailSender emailSender = new EmailSender();
//        private SmsSender smsSender = new SmsSender();
//
//        public void SendNotification(string message)
//        {
//            emailSender.SendEmail(message);
//            smsSender.SendSms(message);
//        }
//    }

//    class EmailSender {
//        public void sendEmail(String message) {
//            System.out.println("Email sent: " + message);
//        }
//    }
//
//    class SmsSender {
//        public void sendSms(String message) {
//            System.out.println("SMS sent: " + message);
//        }
//    }
//
//    class NotificationService {
//
//        private EmailSender emailSender = new EmailSender();
//        private SmsSender smsSender = new SmsSender();
//
//        public void sendNotification(String message) {
//            emailSender.sendEmail(message);
//            smsSender.sendSms(message);
//        }
//    }

    interface MessageSender {
        void send(String message);
    }

    class EmailSender implements MessageSender {
        public void send(String message) {
            System.out.println("Email sent: " + message);
        }
    }

    class SmsSender implements MessageSender {
        public void send(String message) {
            System.out.println("SMS sent: " + message);
        }
    }


    class NotificationService {

        private List<MessageSender> senders;

        public NotificationService(List<MessageSender> senders) {
            this.senders = senders;
        }

        public void sendNotification(String message) {
            for (MessageSender sender : senders) {
                sender.send(message);
            }
        }
    }

}
