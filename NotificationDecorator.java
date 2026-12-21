// Décorateur abstrait : il implémente Notification et en contient une
public abstract class NotificationDecorator implements Notification {
    protected final Notification notification;

    protected NotificationDecorator(Notification notification) {
        this.notification = notification;
    }

    public boolean envoyer(String message, String destinataire) {
        return notification.envoyer(message, destinataire);
    }

    public String getCanal() {
        return notification.getCanal();
    }
}
