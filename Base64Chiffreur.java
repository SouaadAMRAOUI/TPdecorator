import java.util.Base64;

// fourni dans l'énoncé
public class Base64Chiffreur implements Chiffreur {
    @Override
    public String chiffrer(String message) {
        return Base64.getEncoder().encodeToString(message.getBytes());
    }
}
