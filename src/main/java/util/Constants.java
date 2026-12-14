package util;

public class Constants {
    public static class Resp {
        public static final char CR = '\r';
        public static final char LF = '\n';
        public static final String CRLF = "\r\n";
        public static final int EOF = -1;
        public static final char BULK_STRING_IDENTIFIER = '$';
        public static final char ARRAY_IDENTIFIER = '*';
    }

    public static class Commands {
        public static final String ECHO = "ECHO";
        public static final String PING = "PING";
        public static final String SET = "SET";
        public static final String GET = "GET";
        public static final String EXPIRATION = "EX";
        public static final String PRECISION_EXPIRATION = "PX";
    }

    public static class Null {
        public static final int NULL_ARRAY = -1;
        public static final String NULL_BULK_STRING = "$-1\r\n";

    }
}
