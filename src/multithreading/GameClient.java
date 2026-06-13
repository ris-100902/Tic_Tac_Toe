package multithreading;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

class GameClient {
    public static void main(String[]args) throws IOException {
        try (Socket socket = new Socket("localhost", 8080)) {
            new Thread(() -> {
                try (
                    BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                ) {
                    IO.println("Connected to Server");
   
                    String msgFromServer;
                    IO.println("Server response -> \n");
                    while ((msgFromServer = in.readLine()) !=null) {
                        IO.println(msgFromServer);
                    }
                } catch (IOException e) {
                    System.err.println(e.getMessage());
                }
            }).start();

            try (
                BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            ){
                String input;
                while ((input = br.readLine()) != null) {
                    out.println(input);
                }
            } catch (Exception e) {
            }
        }
    }
}