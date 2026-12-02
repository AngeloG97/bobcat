package gr.angelo;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import org.apache.commons.collections4.SetUtils;

public abstract class HttpRequest {
    String method;
    String resource;
    String version;
    HashMap<String, Object> headersAndValues;
    HashMap<String, Object> body;

    public HttpRequest(String method, String resource, String version, HashMap<String, Object> headersAndValues, HashMap<String, Object> body) {
        if (Arrays.asList(validMethods).contains(method) && Arrays.asList(validVersions).contains(version) && Arrays.asList(validResources).contains(resource)
                && SetUtils.intersection(headersAndValues.keySet(),validHeaders)) {
            this.method = method;
            this.resource = resource;
            this.version = version;
            this.headers = headers;
            this.body = body;
        }
    }

    public HttpRequest(String method, String resource, String version, HashMap<String, Object> headers) {
        this(method, resource, version, headers, null);
    }

    public HttpRequest(String method, String resource, String version) {
        this(method, resource, version, null, null);
    }

    String[] validMethods = new String[]{"GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS", "HEAD",
            "ACL", "BASELINE-CONTROL", "BIND", "CHECKIN", "CHECKOUT", "CONNECT", "COPY", "LABEL", "LINK",
            "LOCK", "M-SEARCH", "MERGE", "MKACTIVITY", "MKCALENDAR", "MKCOL", "MKREDIRECTREF", "MKWORKSPACE",
            "MOVE", "NOTIFY", "ORDERPATCH", "PROPFIND", "PROPPATCH", "PURGE", "QUERY", "REBIND", "REPORT",
            "SEARCH", "SOURCE", "SUBSCRIBE", "TRACE", "UNBIND", "UNCHECKOUT UNLINK", "UNLOCK", "UNSUBSCRIBE",
            "UPDATE", "UPDATEREDIRECTREF", "VERSION-CONTROL"};

    String[] validResources = new String[]{"/"};


    String[] validVersions = new String[]{"HTTP/1.1"};

    String[] validHeaderz = new String[]{"A-IM", "Accept", "Accept-Charset", "Accept-Datetime",
            "Accept-Encoding", "Accept-Language", "Access-Control-Request-Method, Access-Control-Request-Headers",
            "Authorization", "Cache-Control", "Connection", "Content-Digest", "Content-Encoding", "Content-Length",
            "Content-MD5", "Content-Type", "Cookie", "Date", "Expect", "Forwarded", "From", "Host", "HTTP2-Settings",
            "If-Match", "If-Modified-Since", "If-None-Match", "If-Range", "If-Unmodified-Since", "Max-Forwards",
            "Origin", "Pragma", "Prefer", "Proxy-Authorization", "Range", "Referer", "TE", "Trailer",
            "Transfer-Encoding", "User-Agent", "Upgrade", "Via", "Warning", "Upgrade-Insecure-Requests", "X-Requested-With", "DNT",
            "X-Forwarded-For", "X-Forwarded-Host", "X-Forwarded-Proto", "Front-End-Https", "X-Http-Method-Override",
            "X-ATT-X-Request-ID", "X-Correlation-ID", "Correlation-ID", "Save-Data", "Sec-GPC"};
    HashSet<String> validHeaders = new HashSet<>(Arrays.asList(validHeaderz));
}
