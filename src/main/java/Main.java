import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static resp.RespEncoder.encodeBulkString;
import static resp.RespParser.readCommand;
import static util.Constants.Commands.*;
import static util.Constants.Null.NULL_BULK_STRING;
import static util.Constants.Resp.CRLF;

public class Main {
    public static void main(String[] args) {
        int port = 6379;

        try (ServerSocket serverSocket = new ServerSocket(port)) {

            ExecutorService executorService = Executors.newFixedThreadPool(10);

            while (true) {
                Socket client = serverSocket.accept();
                System.out.printf("Server is up and listening on port: %d%n", port);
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
            ConcurrentHashMap<String, String> store = new ConcurrentHashMap<>();

            while (true) {
                List<String> command = readCommand(input);

                if (command == null) {
                    break;
                }

                String firstCommand = command.getFirst();

                switch (firstCommand) {
                    case PING:
                        output.write(("+PONG" + CRLF).getBytes());
                        break;
                    case ECHO:
                        String response = command.get(1);
                        output.write(encodeBulkString(response));
                        break;
                    case SET:
                        store.put(command.get(1), command.get(2));
                        output.write(("+OK" + CRLF).getBytes());
                        break;
                    case GET:
                        String getVal = store.get(command.get(1));
                        if (!Objects.isNull(getVal)) {
                            output.write(encodeBulkString(getVal));
                            break;
                        }
                        output.write(NULL_BULK_STRING.getBytes());
                        break;
                }
                output.flush();
            }
        } catch (IOException e) {
            System.out.println(
                    "Client disconnected: " + e.getMessage()
            );
        }
    }
}
