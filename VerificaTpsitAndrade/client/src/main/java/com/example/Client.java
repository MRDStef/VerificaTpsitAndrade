package com.example;

import java.io.BufferedReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        Socket clientSocket = new Socket("localhost", 3000);
        BufferedReader in = new BufferedReader(new java.io.InputStreamReader(clientSocket.getInputStream()));
        PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);

        if (in.readLine().equals("WELCOME")) {
            System.out.println("\nConnessione effettuata.");
        }

        String linea = "";

        while (true) {
            System.out.println("Inserisci nome utente:");
            
            linea = scanner.nextLine();
            out.println("LOGIN " + linea);
            
            linea = in.readLine();
            if (linea.equals("OK")) {
                break;
            }
            else if (linea.equals("ERR USERINUSE")) {
                System.out.println("Utente in uso!");
            }
            else if (linea.equals("ERR LOGINREQUIRED")) {
                System.out.println("Login non riuscito, riprova.");
            }
        }

        do {
            System.out.println("\n\n\nInserisci un comando: \n1:view\n2:buy\n3:quit");
            linea = scanner.nextLine().toLowerCase();

            switch (linea) {
                case "view":
                    out.println("N");
                    linea = in.readLine();
                    linea = linea.substring(6);
                    System.out.println(linea);
                    break;

                case "buy":
                    out.println("BUY");
                    System.out.println("Inserire tipo di biglietto (Gold, Pit, Parterre) e la quantita' desiderata ['Gold 2']");
                    out.println(scanner.nextLine());
                    linea = in.readLine();
                    if(linea.equals("OK")){
                        System.out.println("Biglietti comprati con successo");
                    }
                    else if (linea.equals("KO")){
                        System.out.println("Quantita biglietti non disponibile");
                    }
                    else if (linea.equals("ERR SYNTAX")){
                        System.out.println("Attenzione: guarda se hai scritto per bene");
                    }
                    break;
            
                case "quit":
                    out.println("QUIT");
                    break;
                default:
                    System.out.println("comando inesistente");
                    break;
            }
        }while (!linea.equals("quit"));
    
        scanner.close();
    }

}