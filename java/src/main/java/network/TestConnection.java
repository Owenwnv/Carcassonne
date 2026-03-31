package network;
import java.util.List;

public class TestConnection {
    public static void main(String[] args) throws Exception {
        String player1 = args.length > 0 ? args[0] : "player1";
        String player2 = args.length > 1 ? args[1] : "player2";

        System.out.println("En attente des joueurs... Ouvrez React sur localhost:3001");
        System.out.println("Démarrage dans 10 secondes...");
        Thread.sleep(10000);

        Supervisor sup = new Supervisor("ws://localhost:3000", List.of(player1, player2));
        sup.connectBlocking();

        System.out.println("Partie lancée ! " + player1 + " vs " + player2);

        // garder le programme vivant jusqu'à CLOSES
        while (sup.isOpen()) {
            Thread.sleep(5000);
        }
        System.out.println("Partie terminée.");
    }
}