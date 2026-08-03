package java_homework.notification;

public class CallNotification extends Notification {

	public CallNotification(String recipient, String message) {
		super(recipient, message);
	}
	
	public void send() {
		System.out.println("電話番号：" + getRecipient() + " に「" + getMessage() + "」");
	}

}
