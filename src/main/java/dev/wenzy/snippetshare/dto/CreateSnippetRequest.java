package dev.wenzy.snippetshare.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CreateSnippetRequest {

    @Size(max = 100, message = "title length must be <= 100")
    private String title;

    @NotBlank(message = "content cannot be blank")
    @Size(max = 10_000, message = "content length must be <= 10000")
    private String content;

    private String language;

    private String expireIn;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public String getExpireIn() {
        return expireIn;
    }

    public void setExpireIn(String expireIn) {
        this.expireIn = expireIn;
    }
}
