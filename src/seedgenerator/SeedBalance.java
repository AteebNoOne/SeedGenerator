import com.google.bitcoin.core.NetworkParameters;
import com.google.bitcoin.kits.WalletAppKit;
import com.google.bitcoin.params.MainNetParams;
import com.google.bitcoin.store.UnreadableWalletException;
import org.bitcoinj.core.*;
import org.bitcoinj.kits.WalletAppKit;
import org.bitcoinj.params.MainNetParams;
import org.bitcoinj.script.Script;
import org.bitcoinj.wallet.DeterministicSeed;
import org.bitcoinj.wallet.UnreadableWalletException;
import org.bitcoinj.wallet.Wallet;

public class SeedBalance {

    public static void main(String[] args) throws UnreadableWalletException {
        // Replace "your_seed_here" with your actual seed
        String seed = "spin toast nature message assist base dynamic critic wonder diary resource decrease inhale accident blanket appear march invite fuel gossip duty cluster furnace country";

        // Initialize the BitcoinJ wallet kit
        NetworkParameters params = MainNetParams.get();
        WalletAppKit kit = new WalletAppKit(params, new java.io.File("."), "wallet");
        kit.startAsync();
        kit.awaitRunning();

        // Restore the wallet from the seed
        DeterministicSeed deterministicSeed = new DeterministicSeed(seed, null, "", 0L);
        Wallet wallet = Wallet.fromSeed(params, deterministicSeed, Script.ScriptType.P2TR);

        // Add the restored wallet to the wallet kit
        kit.wallet().addWallet(wallet);

        // Print the wallet balance
        Coin balance = wallet.getBalance();
        System.out.println("Wallet balance: " + balance.toFriendlyString());

        // Stop the BitcoinJ wallet kit
        kit.stopAsync();
        kit.awaitTerminated();
    }
}
