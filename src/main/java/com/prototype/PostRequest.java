package com.prototype;

public class PostRequest extends HttpRequest {
    private String body;

    public PostRequest(String url, String body) {
        super(url);
        this.body = body;
    }

    protected PostRequest(PostRequest source) {
        super(source);
        this.body = source.body;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    @Override
    public PostRequest clone() {
        return new PostRequest(this);
    }
}
