public class RetryDecorator extends NotificationDecorator {
    private final int maxTentatives;

    public RetryDecorator(Notification n, int maxTentatives) {
        super(n);
        this.maxTentatives = maxTentatives;
    }

    @Override
    public boolean envoyer(String message, String destinataire) {
        System.out.println("Nombre maximum de tentatives : " + maxTentatives);
        for (int i = 1; i <= maxTentatives; i++) {
            System.out.println("Tentative " + i);
            if (super.envoyer(message, destinataire)) {
                System.out.println("Envoi réussi !");
                return true;
            }
        }
        System.out.println("Echec définitif de l'envoi");
        return false;
    }
}
