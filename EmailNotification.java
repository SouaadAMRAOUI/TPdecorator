public class EmailNotification implements Notification {
    public boolean envoyer(String message, String destinataire) {
        System.out.println("[EMAIL] A : " + destinataire + " | Message : " + message);
        if (Math.random() < 0.05) { // 5% d'échec
            System.out.println("[EMAIL] Erreur: Serveur SMTP indisponible");
            return false;
        }
        return true;
    }

    public String getCanal() { return "EMAIL"; }
}
