package com.prototype;

public class GetRequest extends HttpRequest {

    public GetRequest(String url) {
        super(url);
    }

    protected GetRequest(GetRequest source) {
        super(source);
    }

    @Override
    public GetRequest clone() {
        return new GetRequest(this);
    }
}
