package util;

public class Constants {
    public static class Resp {
        public static final char CR = '\r';
        public static final char LF = '\n';
        public static final String CRLF = "\r\n";
        public static final int EOF = -1;
        public static final char BULK_STRING_IDENTIFIER = '$';
        public static final char ARRAY_IDENTIFIER = '*';
        public static final int NULL_ARRAY = -1;
    }

    public static class Commands {
        public static final String ECHO = "ECHO";
        public static final String PING = "PING";
        public static final String PONG = "PONG";
    }
}
