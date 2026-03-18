package network;

public class TestConnection {
    public static void main(String[] args) throws Exception {
        ReflectorClient client = new ReflectorClient("ws://172.18.12.91:3000", "java-bot");
        
        System.out.println("Connexion au réflecteur...");
        client.connectBlocking();
        
        while (!client.isGameOver()) {
            Thread.sleep(100);
        }
    
        client.leave();
        client.closeBlocking();
        
        System.out.println("Déconnecté.");
        
    }
} 
