package org.httpServer.serverResponse;

import java.util.Map;

public record ServerResponse(String httpVersion, int status, String statusTitle, Map<String, String> headers, String body) {
    public String toString(){
        StringBuilder headersString = new StringBuilder();
        for(var entry : headers.entrySet()){
            headersString.append(entry.getKey()).append(": ").append(entry.getValue()).append("\r\n");
        }
        return String.format("%s %s %s \r\n" +
                "%s \r\n"+
                "%s \r\n\r\n",
                httpVersion, status, statusTitle, headersString, body);
    }
}
