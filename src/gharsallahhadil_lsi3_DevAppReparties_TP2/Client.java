package gharsallahhadil_lsi3_DevAppReparties_TP2;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        String host = "localhost";
        int port = 1234;

        try (Socket socket = new Socket(host, port)) {
            System.out.println("Connecté au serveur.");

            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            Scanner scanner = new Scanner(System.in);

            // Entrer l'opération par le client
            System.out.print("Entrez l'opération à traiter (ex: 5 + 3) : ");
            String operation = scanner.nextLine();

            // Valider avant d'envoyer
            if (valider(operation)) {
                // Envoyer l'opération au serveur
                out.println(operation);

                // Lire la réponse du serveur
                String resultat = in.readLine();
                System.out.println("Résultat reçu : " + resultat);
            } else {
                System.out.println("Opération invalide. Format attendu : <nombre1> <opérateur> <nombre2>");
            }

            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static boolean valider(String operation) {
        if (operation == null || operation.isEmpty()) return false;

        String[] DonneeClient = operation.trim().split(" ");
        if (DonneeClient.length != 3) return false;

        try {
            double op1 = Double.parseDouble(DonneeClient[0]);
            String operateur = DonneeClient[1];
            double op2 = Double.parseDouble(DonneeClient[2]);

            return operateur.equals("+") || operateur.equals("-") ||
                   operateur.equals("*") || operateur.equals("/");
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
