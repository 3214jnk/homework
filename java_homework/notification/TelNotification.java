package java_homework.notification;

public class TelNotification extends Notification {

	public TelNotification(String recipient, String message) {
		super(recipient, message);
	}
	
	public void send() {
		System.out.println("電話：" + getRecipient() + " に「" + getMessage() + "」");
	}

}
