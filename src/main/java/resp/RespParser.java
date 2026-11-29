package resp;

import java.io.IOException;
import java.io.InputStream;

import static util.Constants.EOF;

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

        // $ karakterini oku ve doğrula
        // readLine() ile uzunluğu oku
        // String uzunluğunu integer'a dönüştür
        // readNBytes(length) ile içeriği oku
        // Sonraki \r\n karakterlerini doğrula
        // UTF-8 String döndür

        return "";
    }
}
