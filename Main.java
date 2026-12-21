public class Main {
    public static void main(String[] args) {
        // email + retry + chiffrement
        // le chiffrement est à l'extérieur : on chiffre une seule fois
        Notification notif = new ChiffrementDecorator(
                new RetryDecorator(new EmailNotification(), 3),
                new Base64Chiffreur());

        notif.envoyer("Bonjour, votre commande est prête", "AMRAOUI.Souaad@example.com");
    }
}
