package gr.angelo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class HttpRequestValidator {

    String[] validMethods = new String[]{"GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS", "HEAD",
            "ACL", "BASELINE-CONTROL", "BIND", "CHECKIN", "CHECKOUT", "CONNECT", "COPY", "LABEL", "LINK",
            "LOCK", "M-SEARCH", "MERGE", "MKACTIVITY", "MKCALENDAR", "MKCOL", "MKREDIRECTREF", "MKWORKSPACE",
            "MOVE", "NOTIFY", "ORDERPATCH", "PROPFIND", "PROPPATCH", "PURGE", "QUERY", "REBIND", "REPORT",
            "SEARCH", "SOURCE", "SUBSCRIBE", "TRACE", "UNBIND", "UNCHECKOUT UNLINK", "UNLOCK", "UNSUBSCRIBE",
            "UPDATE", "UPDATEREDIRECTREF", "VERSION-CONTROL"};



//    static boolean isGet(List<String> request) {    //static or nah? //isValidGet vs isGet?
//        String r0 = request.get(0);
//        ArrayList<String> keyElements = new ArrayList<>(Arrays.asList(r0.getText().split(" ")));
//
//        if (keyElements.size() != 3) {
//            return false;
//        } else return "GET".equals(keyElements.get(0)) && keyElements.get(1).startsWith("/") && "HTTP/1.1".equals(keyElements.get(2)); //resource validator? //maybe split validators?
//    }

}
