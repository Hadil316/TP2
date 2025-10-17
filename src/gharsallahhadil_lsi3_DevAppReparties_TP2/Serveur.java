package gharsallahhadil_lsi3_DevAppReparties_TP2;

import java.io.*;
import java.net.*;

public class Serveur {
    public static void main(String[] args) {
        int port = 1234;
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Serveur en attente de connexion sur le port " + port);
            Socket socket = serverSocket.accept();
            System.out.println("Client connecté.");

            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            // Lire l'opération du client
            String operation = in.readLine(); 
            System.out.println("Opération envoyée par le client : " + operation);

            // Vérifie que l'opération n'est pas null
            if (operation == null) {
                System.out.println("Aucune opération reçue (null).");
                out.println("Erreur : aucune opération reçue.");
            } else {
                String resultat = traiterOperation(operation);
                out.println(resultat); 
            }

            socket.close();
            System.out.println("Connexion fermée.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static String traiterOperation(String operation) {
        try {
            String[] DonneeClient = operation.trim().split(" ");
            if (DonneeClient.length != 3)
                return "Erreur : format invalide. Format attendu : <nombre1> <opérateur> <nombre2>";

            double op1 = Double.parseDouble(DonneeClient[0]);
            String operateur = DonneeClient[1];
            double op2 = Double.parseDouble(DonneeClient[2]);
            double resultat;

            switch (operateur) {
                case "+":
                    resultat = op1 + op2;
                    break;
                case "-":
                    resultat = op1 - op2;
                    break;
                case "*":
                    resultat = op1 * op2;
                    break;
                case "/":
                    if (op2 == 0)
                        return "Erreur : division par zéro impossible";
                    resultat = op1 / op2;
                    break;
                default:
                    return "Erreur : opérateur non reconnu";
            }
            return "Résultat = " + resultat;
        } catch (NumberFormatException e) {
            return "Erreur : les opérandes doivent être des nombres";
        }
    }
}


  



