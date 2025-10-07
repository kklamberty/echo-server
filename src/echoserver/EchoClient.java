package echoserver;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

public class EchoClient {
   public EchoClient() {
   }

   public static void main(String[] args) {
      String location;
      if (args.length > 0) {
         location = args[0];
      } else {
         location = "127.0.0.1";
      }

      try {
         Socket socket = new Socket(location, 6013);
         OutputStream writer = socket.getOutputStream();
         InputStream input = socket.getInputStream();

         int tempChar;
         while((tempChar = System.in.read()) != -1) {
            writer.write(tempChar);
            int tempChar1 = input.read();
            System.out.write(tempChar1);
         }

         socket.shutdownOutput();
         System.out.flush();
      } catch (IOException var7) {
         System.err.println(var7);
      }

   }
}