package network;

import java.util.List;



public class TestConnection {
    public static void main(String[] args) throws Exception {
        String playerId = args.length > 0 ? args[0] : "bot1";
        String opponent = args.length > 1 ? args[1] : "bot2";

        ReflectorClient client = new ReflectorClient("ws://localhost:3000", playerId);
        client.connectBlocking();

        if (playerId.equals(args[0]) && args.length > 1) {
            Supervisor sup = new Supervisor("ws://localhost:3000", List.of(playerId, opponent));
            sup.connectBlocking();
        }

        while (!client.isGameOver()) {
            Thread.sleep(100);
        }

        client.leave();
        client.closeBlocking();
        System.out.println("Déconnecté.");
    }
}