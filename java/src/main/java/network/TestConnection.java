package network;

public class TestConnection {
    public static void main(String[] args) throws Exception {
        ReflectorClient client = new ReflectorClient("ws://localhost:3000", "java-bot");
        
        System.out.println("Connexion au réflecteur...");
        client.connectBlocking();
        
        Thread.sleep(5000);
    
        client.leave();
        client.closeBlocking();
        
        System.out.println("Déconnecté.");
    }
}
