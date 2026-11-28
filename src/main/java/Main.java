import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.classfile.constantpool.Utf8Entry;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Collections;
import java.util.List;

import static java.lang.System.in;

public class Main {
  public static void main(String[] args){
    // You can use print statements as follows for debugging, they'll be visible when running tests.
    System.out.println("Logs from your program will appear here!");

    //  Uncomment the code below to pass the first stage
        ServerSocket serverSocket = null;
        Socket clientSocket = null;
        int port = 6379;
        try {
          serverSocket = new ServerSocket(port);
          // Since the tester restarts your program quite often, setting SO_REUSEADDR
          // ensures that we don't run into 'Address already in use' errors
          serverSocket.setReuseAddress(true);
          // Wait for connection from client.
          clientSocket = serverSocket.accept();

          List<Byte> inputArray = new java.util.ArrayList<>(Collections.emptyList());
          String output = "";
          while (true) {
              int input = clientSocket.getInputStream().read();
              if (input == -1) {
                  output = inputArray.stream().map(Object::toString).toString();
                  break;
              }
              inputArray.add((byte) input);
          }

          if (Constants.REDIS_PING.equals(output)) {
              clientSocket.getOutputStream().write("+PONG\r\n".getBytes());
          }
        } catch (IOException e) {
          System.out.println("IOException: " + e.getMessage());
        } finally {
          try {
            if (clientSocket != null) {
              clientSocket.close();
            }
          } catch (IOException e) {
            System.out.println("IOException: " + e.getMessage());
          }
        }
  }
}
