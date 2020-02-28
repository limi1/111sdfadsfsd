package cn.xyg.filter;

import lombok.Data;

@Data
public class RequestData {
    private Head head;
    private Body body;
    private String type = "REQUEST";
    private String version = "1.0";

    public static class Head {
        private String host;
        private String accept;
        private String contentType;

        private String user;
        private String token;
        private String password;
        private String requestID;
    }

    public static class Body {
        private String jsonStr;
    }
}
