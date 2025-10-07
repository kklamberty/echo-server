package echoserver;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class EchoServer {
   public EchoServer() {
   }

   public static void main(String[] args) {
      try {
         ServerSocket sock = new ServerSocket(6013);

         while(true) {
            Socket client = sock.accept();
            System.out.println("Client connected");
            InputStream input = client.getInputStream();
            OutputStream writer = client.getOutputStream();

            int readChar;
            while((readChar = input.read()) != -1) {
               writer.write(readChar);
            }

            writer.flush();
            client.shutdownOutput();
            System.out.println("Client disconnected");
         }
      } catch (IOException var6) {
         System.err.println(var6);
      }
   }
}