public class SMSNotification implements Notification {
    public boolean envoyer(String message, String destinataire) {
        System.out.println("[SMS] A : " + destinataire + " | Message : " + message);
        if (Math.random() < 0.05) {
            System.out.println("[SMS] Erreur: Opérateur télécom inaccessible");
            return false;
        }
        return true;
    }

    public String getCanal() { return "SMS"; }
}
