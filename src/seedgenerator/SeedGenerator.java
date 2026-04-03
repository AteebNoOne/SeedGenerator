import org.bitcoinj.crypto.MnemonicCode;
import java.security.SecureRandom;

public class SeedGenerator {
    public static void main(String[] args) throws Exception {
        SecureRandom secureRandom = new SecureRandom();
        byte[] entropy = new byte[16];
        secureRandom.nextBytes(entropy);
        MnemonicCode mnemonicCode = new MnemonicCode();
        String seed = String.join(" ", mnemonicCode.toMnemonic(entropy));
        System.out.println("Seed: " + seed);
    }
}
