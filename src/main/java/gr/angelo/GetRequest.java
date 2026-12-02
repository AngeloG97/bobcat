package gr.angelo;

public class GetRequest extends HttpRequest{

    public GetRequest(String resource, String version){
            super("GET", resource, version);
    }
}
