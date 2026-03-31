package network;
import java.util.List;

public class TestConnection {
    public static void main(String[] args) throws Exception {
        String playerId = args.length > 0 ? args[0] : "bot1";
        String opponent = args.length > 1 ? args[1] : "bot2";

        ReflectorClient client = new ReflectorClient("ws://localhost:3000", playerId, true);
        client.connectBlocking();

        ReflectorClient client2 = new ReflectorClient("ws://localhost:3000", opponent, false);
        client2.connectBlocking();

        System.out.println("Démarrage dans 3 secondes...");
        Thread.sleep(10000);

        Supervisor sup = new Supervisor("ws://localhost:3000", List.of(playerId, opponent));
        sup.connectBlocking();

        while (!client.isGameOver()) {
            Thread.sleep(100);
        }

        client.leave();
        client.closeBlocking();
        client2.leave();
        client2.closeBlocking();
        System.out.println("Déconnecté.");
    }
}