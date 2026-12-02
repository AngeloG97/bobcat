package gr.angelo;

public abstract class HttpResponse {
    String version;
    int statusNumber;
    String statusMessage;

    public HttpResponse(String version, int statusNumber, String statusMessage) {
        this.version = version;
        this.statusNumber = statusNumber;
        this.statusMessage = statusMessage;
    }
}