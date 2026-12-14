package resp;

import util.Constants;

import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;

public class RespEncoder {

    public static byte[] encodeBulkString(String value) {
        // $5\r\nhello\r\n
        byte[] data = value.getBytes(StandardCharsets.UTF_8); // hello

        String header = "$" + data.length + Constants.Resp.CRLF;
        byte[] headerBytes = header.getBytes(StandardCharsets.UTF_8); // $5\r\n
        byte[] terminator = "\r\n".getBytes(StandardCharsets.UTF_8); // \r\n

        ByteArrayOutputStream result = new ByteArrayOutputStream();
        result.writeBytes(headerBytes);
        result.writeBytes(data);
        result.writeBytes(terminator);

        return result.toByteArray();
    }
}
