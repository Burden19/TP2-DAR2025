package serverPackage;
import java.io.*;
import java.net.*;
public class Server {
    public static void main(String[] args) {
        try {
            //Première étape
            ServerSocket serverSocket = new ServerSocket(1234);
            System.out.println("Je suis un serveur en attente la connexion d'un client ");

            //Deuxième étape
            Socket clientSocket = serverSocket.accept();
            System.out.println("Un client est connecté");
            //

            BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
            //
            String operation = in.readLine();
            System.out.println("Opération reçue : " + operation);
            //
            String[] parts = operation.split(" ");
            double op1 = Double.parseDouble(parts[0]);
            String operator = parts[1];
            double op2 = Double.parseDouble(parts[2]);
            double result = 0;
            //
            switch (operator) {
                case "+":
                    result = op1 + op2;
                    break;
                case "-":
                    result = op1 - op2;
                    break;
                case "*":
                    result = op1 * op2;
                    break;
                case "/":
                    result = (op2 != 0) ? op1 / op2 : Double.NaN;
                    break;
                default:
                    out.println("Erreur : opérateur inconnu");
                    clientSocket.close();
                    return;
            }
            //
            out.println("Résultat : " + result);

            clientSocket.close();
            System.out.println("Connexion terminée.");






            //Dernière étape
            clientSocket.close();
            serverSocket.close();
            System.out.println("Connexion terminée");

        } catch (IOException e) {
            System.out.println("Erreur serveur : " + e.getMessage());
            e.printStackTrace();
        }
    }
}