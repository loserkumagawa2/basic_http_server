package org.httpServer;


import org.httpServer.serverRequest.ServerRequest;
import org.httpServer.serverResponse.ServerResponse;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class Main {
    public static void main(String[] args) throws IOException {

        try (ServerSocket serverSocket = new ServerSocket(8080)) {
            while(true){
                try (Socket clientSocket = serverSocket.accept()){
                    handleClient(clientSocket);
                }
            }
        }
    }

    private static void handleClient(Socket clientSocket) throws IOException {
        BufferedReader in = new BufferedReader(
                new InputStreamReader(clientSocket.getInputStream())
        );
        BufferedWriter out = new BufferedWriter(
                new OutputStreamWriter(clientSocket.getOutputStream())
        );

        StringBuilder sb = new StringBuilder();
        String line;
        while (!(line = in.readLine()).isBlank()) {
            sb.append(line + "\r\n");
        }

        ServerRequest serverRequest = ServerRequest.from(sb.toString());
        System.out.println(serverRequest);

        var serverResponse = new ServerResponse("HTTP/1.1",200,"OK",serverRequest.headers(),"<b>It works!</b>");

        System.out.println(serverResponse);
        out.write(serverResponse.toString());
        out.flush();
    }
}