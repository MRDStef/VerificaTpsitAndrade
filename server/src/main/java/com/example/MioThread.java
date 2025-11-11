package com.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class MioThread extends Thread{
    private static Integer id = 0;
    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;
    static List<Integer> disponibilita;
    static List<String> users = new ArrayList<>();

    public MioThread(Socket s) throws IOException {
        socket = s;
        
        in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        out = new PrintWriter(socket.getOutputStream(), true);
        
        if(id == 0){
            disponibilita = new ArrayList<>();
            disponibilita.add(10); // Gold
            disponibilita.add(30); // Pit
            disponibilita.add(60); // Parterre
        }

        id++;
    }

    @Override
    public void run() {
        boolean loginSuccess = false;
        out.println("WELCOME");
        String[] login = {"",""};
        try {
            while (!loginSuccess) {   
                login = in.readLine().split(" ", 2);
                if(login[1] == ""){
                    out.println("ERR LOGINREQUIRED");
                }
                if(users.contains(login[1])){
                    out.println("ERR USERINUSE");
                }
                else{
                    out.println("OK");
                    users.add(login[1]);
                    loginSuccess = true;
                }
            }
        } 
        catch (IOException e) {
        }
    
        try {
            while(true){
                String linea = in.readLine();
                if(linea.equals("QUIT")){
                    users.remove(login[1]);
                    out.println("BYE");
                    socket.close();
                }

                else if(linea.equals("N")){
                    out.println("AVAIL Gold:" + disponibilita.get(0) + " Pit:" + disponibilita.get(1) + " Parterre:" + disponibilita.get(2));
                }
                else if(linea.equals("BUY")){
                    String[] ticket = {"",""};
                    ticket = in.readLine().split(" ",2);
                    String result = "";
                    switch(ticket[0]){
                        case "Gold":
                            if(disponibilita.get(0) >= Integer.parseInt(ticket[1])){
                                disponibilita.set(0, disponibilita.get(0) - Integer.parseInt(ticket[1]));                                    
                                result = "OK";
                            }
                            else{
                                result = "KO";
                            }
                            break;
                    
                        case "Pit":
                            if(disponibilita.get(1) >= Integer.parseInt(ticket[1])){
                                disponibilita.set(1, disponibilita.get(1) - Integer.parseInt(ticket[1]));
                                result = "OK";
                            }
                            else{
                                result = "KO";
                            }
                            break;

                        case "Parterre":
                            if(disponibilita.get(2) >= Integer.parseInt(ticket[1])){
                                disponibilita.set(2, disponibilita.get(2) - Integer.parseInt(ticket[1]));
                                result = "OK";
                            }
                            else{
                                result = "KO";
                            }
                            break;
                    
                        default:
                            result = "ERR SYNTAX";
                            break;
                    }
                    out.println(result);
                    
                }
                else{
                    out.println("ERR UNKNOWNCMD");
                }
            }
            
        } catch (IOException e) {
        }
        
    
    }

    
        
}
