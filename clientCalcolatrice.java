import java.io.*;
import java.net.*;
import java.util.Scanner;

public class ClientCalcolatrice {
    public static void main(String[] args) {
        String host = "127.0.0.1";
        int port = 6789;

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Inserisci l'operazione da calcolare (es. 5 + 3 oppure 10 / 2): ");
            String operazione = scanner.nextLine();

            // Stabilisce la connessione con il server
            try (Socket socket = new Socket(host, port);
                 BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                 PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {

                System.out.println("\n[+] Connesso al server " + host + ":" + port);

                // Invia la stringa letta da tastiera al server
                out.println(operazione);

                // Attende e stampa la risposta elaborata dal server
                String risposta = in.readLine();
                System.out.println("    Risposta dal server -> " + risposta);

            } catch (ConnectException e) {
                System.err.println("\n[!] Errore: Impossibile connettersi al server. Assicurati che sia in esecuzione.");
            } catch (IOException e) {
                System.err.println("\n[!] Errore di I/O: " + e.getMessage());
            }
        }
    }
}
