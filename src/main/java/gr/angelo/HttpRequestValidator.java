package gr.angelo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class HttpRequestValidator {

    String httpVersion = "HTTP/1.1";

    String[] httpMethods = new String[]{"GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS", "HEAD",
            "ACL", "BASELINE-CONTROL", "BIND", "CHECKIN", "CHECKOUT", "CONNECT", "COPY", "LABEL", "LINK",
            "LOCK", "M-SEARCH", "MERGE", "MKACTIVITY", "MKCALENDAR", "MKCOL", "MKREDIRECTREF", "MKWORKSPACE",
            "MOVE", "NOTIFY", "ORDERPATCH", "PROPFIND", "PROPPATCH", "PURGE", "QUERY", "REBIND", "REPORT",
            "SEARCH", "SOURCE", "SUBSCRIBE", "TRACE", "UNBIND", "UNCHECKOUT UNLINK", "UNLOCK", "UNSUBSCRIBE",
            "UPDATE", "UPDATEREDIRECTREF", "VERSION-CONTROL"};

    String[] HttpRequestHeaders = new String[]{"A-IM", "Accept", "Accept-Charset", "Accept-Datetime",
            "Accept-Encoding", "Accept-Language", "Access-Control-Request-Method, Access-Control-Request-Headers",
            "Authorization", "Cache-Control", "Connection", "Content-Digest", "Content-Encoding", "Content-Length",
            "Content-MD5", "Content-Type", "Cookie", "Date", "Expect", "Forwarded", "From", "Host", "HTTP2-Settings",
            "If-Match", "If-Modified-Since", "If-None-Match", "If-Range", "If-Unmodified-Since", "Max-Forwards",
            "Origin", "Pragma", "Prefer", "Proxy-Authorization", "Range", "Referer", "TE", "Trailer",
            "Transfer-Encoding", "User-Agent", "Upgrade", "Via", "Warning", "Upgrade-Insecure-Requests", "X-Requested-With", "DNT",
            "X-Forwarded-For", "X-Forwarded-Host", "X-Forwarded-Proto", "Front-End-Https", "X-Http-Method-Override",
            "X-ATT-X-Request-ID", "X-Correlation-ID", "Correlation-ID", "Save-Data", "Sec-GPC"};

//    static boolean isGet(List<String> request) {    //static or nah? //isValidGet vs isGet?
//        String r0 = request.get(0);
//        ArrayList<String> keyElements = new ArrayList<>(Arrays.asList(r0.getText().split(" ")));
//
//        if (keyElements.size() != 3) {
//            return false;
//        } else return "GET".equals(keyElements.get(0)) && keyElements.get(1).startsWith("/") && "HTTP/1.1".equals(keyElements.get(2)); //resource validator? //maybe split validators?
//    }

}
