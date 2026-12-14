package resp;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import static util.Constants.Null.NULL_ARRAY;
import static util.Constants.Resp.*;

public class RespParser {

    public static String readLine(InputStream input) throws IOException {
        StringBuilder result = new StringBuilder();
        int value;
        int nextValue;

        while ((value = input.read()) != EOF) {
            if (value == CR) {
                nextValue = input.read();
                if (nextValue == LF) {
                    return result.toString();
                }

                throw new IOException("Invalid RESP line ending");
            }

            result.append((char) value);
        }

        throw new IOException("Unexpected EOF");
    }

    public static String readBulkString(InputStream input) throws IOException {
        int prefix = input.read();
        if (prefix != BULK_STRING_IDENTIFIER) {
            throw new IOException("Expected bulk string prefix '$'");
        }

        String lengthString = readLine(input);
        int length = Integer.parseInt(lengthString);

        byte[] data = input.readNBytes(length);

        if (data.length != length) {
            throw new IOException("Unexpected EOF");
        }

        int cr = input.read();
        int lf = input.read();

        if (CR != cr || LF != lf) {
            throw new IOException("Invalid bulk string terminator");
        }

        return new String(data, StandardCharsets.UTF_8);
    }

    public static List<String> readArray(InputStream input) throws IOException {
        int prefix = input.read();

        if (prefix == EOF) {
            return null;
        }

        if (prefix != ARRAY_IDENTIFIER) {
            throw new IOException("Expected array prefix '*'");
        }

        String lengthString = readLine(input);
        int length = Integer.parseInt(lengthString);

        if (length == NULL_ARRAY) {
            throw new IOException("Null array is not accepted");
        }

        List<String> result = new ArrayList<>();
        for (int i=0; i < length; i++) {
            result.add(readBulkString(input));
        }
        return result;
    }

    public static List<String> readCommand(InputStream input) throws IOException {
         return readArray(input);
    }
}
