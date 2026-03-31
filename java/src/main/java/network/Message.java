package network;

import java.util.ArrayList;
import java.util.List;

/**
 * Représente un message textuel échangé sur le réseau et 
 * facilite son traitement selon le protocole de communication du jeu.
 */
public class Message {

    private final String source;
    private final String keyword;
    private final List<String> params;

    /**
     * Construit un nouveau Message.
     *
     * @param source l'identifiant de l'émetteur du message
     * @param keyword l'action principale (ex: PLACES, OFFERS)
     * @param params la liste des arguments liés à l'action
     */
    public Message(String source, String keyword, List<String> params) {
        this.source = source;
        this.keyword = keyword;
        this.params = params;
    }

    /**
     * Récupère la source ayant émis la requête réseau.
     *
     * @return l'identifiant source
     */
    public String getSource() {
        return source;
    }

    /**
     * Récupère le mot-clé principal définissant la nature du message.
     *
     * @return la commande (mot-clé)
     */
    public String getKeyword() {
        return keyword;
    }

    /**
     * Récupère la totalité des paramètres fournis avec la requête.
     *
     * @return une liste de chaînes contenant les arguments
     */
    public List<String> getParams() {
        return params;
    }

    /**
     * Parse une ligne textuelle brute provenant du réseau pour 
     * la convertir en objet Message manipulable en Java.
     *
     * @param raw la chaîne brute reçue du socket
     * @return une instance de Message, ou null si la ligne est invalide
     */
    public static Message parse(String raw) {
        String[] words = raw.trim().split("\\s+");
        if (words.length < 2) return null;
        List<String> params = new ArrayList<>();
        for (int i = 2; i < words.length; i++) {
            params.add(words[i]);
        }
        return new Message(words[0], words[1], params);
    }

    /**
     * Récupère un paramètre spécifique de la liste grâce à son index.
     *
     * @param i l'index du paramètre désiré
     * @return la valeur du paramètre, ou null s'il n'existe pas
     */
    public String getParam(int i) {
        return i < params.size() ? params.get(i) : null;
    }

    @Override
    public String toString() {
        return source + " " + keyword + " " + String.join(" ", params);
    }
}