package resp;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

import static util.Constants.*;

public class RespParser {

    public String readLine(InputStream input) throws IOException {
        StringBuilder result = new StringBuilder();
        int value;
        int nextValue;

        while ((value = input.read()) != EOF) {
            if (value == '\r') {
                nextValue = input.read();
                if (nextValue == '\n') {
                    return result.toString();
                }

                throw new IOException("Invalid RESP line ending");
            }

            result.append((char) value);
        }

        throw new IOException("Unexpected EOF");
    }

    public String readBulkString(InputStream input) throws IOException {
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
}
