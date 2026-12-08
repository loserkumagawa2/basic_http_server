package org.httpServer.serverRequest;

import java.util.HashMap;
import java.util.Map;

public record ServerRequest(String httpMethod, String path, String httpVersion, String host, Map<String, String> headers) {

    public static ServerRequest from(String request){
        String[] requestLine = request.split("\r\n");
        String[] mainRequest = requestLine[0].split(" ");
        String method = mainRequest[0];
        String path = mainRequest[1];
        String version = mainRequest[2];
        String host = requestLine[1].split(" ")[1];

        Map<String, String> headers = new HashMap<>();

        for (int i=2; i < requestLine.length;i++) {
            String[] header = requestLine[i].split(" ");
            String headerName = header[0].replace(":","");
            headers.put(headerName,header[1]);
        }

        return new ServerRequest(method,path,version,host,headers);
    }

    public String toString(){
        return String.format("method %s, path %s, version %s, host %s, headers %s",
                httpMethod, path, httpVersion, host, headers.toString());
    }
}
