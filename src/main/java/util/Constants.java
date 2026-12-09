package util;

public class Constants {
    public static class Resp {
        public static final String REDIS_PING = "*1\\r\\n$4\\r\\nPING\\r\\n";
        public static final char CR = '\r';
        public static final char LF = '\n';
        public static final int EOF = -1;
        public static final char BULK_STRING_IDENTIFIER = '$';
        public static final char ARRAY_IDENTIFIER = '*';
    }
}
