package gr.angelo;

import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;


public class BobcatHttpServer {
    public static void main(String args[]) {

        ServerSocket ss;
        SocketAddress endpoint = new Endpoint();

        try {
            ss = new ServerSocket(8080);
        } catch (UnknownHostException e) {
//          log.error("Unknown host", e); // USE LOGGERS!
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

//        try {
//            ss.bind(endpoint);
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }

        try {
            Socket s = ss.accept();
            DataInputStream dis = new DataInputStream(s.getInputStream());
            String str = (String)dis.readUTF();
            System.out.println("message= " + str);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        // close the socket when we're done!
        try {
            ss.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    static List<String> requestBuilder(Socket s) throws Exception {
        BufferedReader input = new BufferedReader(new InputStreamReader(s.getInputStream()));
        String tmp;
        List<String> request = new ArrayList<String>();
        while ((tmp = input.readLine()) != null) {
            request.add(tmp);
        }
        return request;
   }

//   static String responseBuilder(List<String> request) {
//        if (HttpRequestValidator.isGet(request)) {
//            return "HTTP/1.1 200 OK\\r\\n\\r\\nRequested path:" + request.get(1) + "\\r\\n";
//        }
//        return "olk";
//    }
}
