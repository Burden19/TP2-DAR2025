package clientPackage;
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        final String HOST = "127.0.0.1";
        final int PORT = 1111;

        try {
            //Première étape
            System.out.println("Je suis un client pas encore connecté...");

            //Deuxième étape
            Socket clientSocket = new Socket(HOST,PORT );
            System.out.println("Je suis un client connecté");
            //
            BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
            //
            Scanner scanner = new Scanner(System.in);

            System.out.print("Entrez le premier nombre : ");
            double op1 = scanner.nextDouble();

            System.out.print("Entrez l'opérateur (+, -, *, /) : ");
            String operator = scanner.next();

            System.out.print("Entrez le deuxième nombre : ");
            double op2 = scanner.nextDouble();

            String operation = op1 + " " + operator + " " + op2;

            //envoi du l'operation complete
            out.println(operation);
            //recu du resultat
            String resultat = in.readLine();

            System.out.println("Résultat reçu du serveur : " + resultat);




            //Dernière étape
            clientSocket.close();
            System.out.println("Connexion terminée");

        } catch (IOException e) {
            System.out.println("Erreur client : " + e.getMessage());
            e.printStackTrace();

        }
    }
}
