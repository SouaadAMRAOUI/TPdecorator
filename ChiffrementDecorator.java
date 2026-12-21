public class ChiffrementDecorator extends NotificationDecorator {
    private final Chiffreur chiffreur;

    public ChiffrementDecorator(Notification n, Chiffreur chiffreur) {
        super(n);
        this.chiffreur = chiffreur;
    }

    @Override
    public boolean envoyer(String message, String destinataire) {
        // on chiffre AVANT d'envoyer
        return super.envoyer(chiffreur.chiffrer(message), destinataire);
    }
}
