import java.io.*;
import java.net.*;

public class ServerCalcolatrice {
    public static void main(String[] args) {
        int port = 6789; // Porta in ascolto

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("[-] Server Calcolatrice avviato sulla porta " + port);

            while (true) {
                // Attende la connessione di un client
                Socket clientSocket = serverSocket.accept();
                System.out.println("[+] Nuovo client connesso: " + clientSocket.getInetAddress());

                // Inizializza i flussi di input/output
                BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);

                // Legge la richiesta
                String richiesta = in.readLine();
                
                if (richiesta != null) {
                    System.out.println("    Richiesta ricevuta: " + richiesta);
                    // Esegue il calcolo e invia la risposta
                    String risposta = eseguiCalcolo(richiesta);
                    out.println(risposta);
                }

                // Chiude la connessione con il client specifico
                clientSocket.close();
                System.out.println("[-] Connessione chiusa con il client.\n");
            }
        } catch (IOException e) {
            System.err.println("[!] Errore del server: " + e.getMessage());
        }
    }

    // Metodo per il parsing della stringa e il calcolo matematico
    private static String eseguiCalcolo(String espressione) {
        try {
            // Divide la stringa usando gli spazi (es. "5 + 3" -> ["5", "+", "3"])
            String[] parti = espressione.trim().split("\\s+");
            
            if (parti.length != 3) {
                return "Errore: Formato non valido. Usa la sintassi 'numero operatore numero' (es. 5 + 3)";
            }

            double num1 = Double.parseDouble(parti[0]);
            String operatore = parti[1];
            double num2 = Double.parseDouble(parti[2]);
            double risultato = 0;

            switch (operatore) {
                case "+": risultato = num1 + num2; break;
                case "-": risultato = num1 - num2; break;
                case "*": risultato = num1 * num2; break;
                case "/":
                    if (num2 == 0) return "Errore: Impossibile dividere per zero";
                    risultato = num1 / num2;
                    break;
                default: 
                    return "Errore: Operatore '" + operatore + "' non supportato";
            }
            return "Risultato: " + risultato;

        } catch (NumberFormatException e) {
            return "Errore: Assicurati di aver inserito valori numerici validi";
        }
    }
}
