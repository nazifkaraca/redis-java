import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) {
        int port = 6379;

        try (ServerSocket serverSocket = new ServerSocket(port)) {

            ExecutorService executorService = Executors.newFixedThreadPool(10);

            while (true) {
                Socket client = serverSocket.accept();

                executorService.submit(() -> handleClient(client));
            }

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void handleClient(Socket client) {
        try (
                Socket socket = client;
                InputStream input = socket.getInputStream();
                OutputStream output = socket.getOutputStream()
        ) {
            byte[] buffer = new byte[1024];
            int bytesRead;

            while ((bytesRead = input.read(buffer)) != -1) {
                output.write("+PONG\r\n".getBytes(StandardCharsets.UTF_8));
                output.flush();
            }

        } catch (IOException e) {
            System.out.println(
                    "Client disconnected: " + e.getMessage()
            );
        }
    }
}
