package com.crio.starter.exchange;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.NotBlank;

// This is the magic annotation that hides null values!
@JsonInclude(JsonInclude.Include.NON_NULL)
public class MemeDto {
    
    // 1. Add the ID field (Notice there is NO @NotBlank here, because the user doesn't send it)
    private String id;

    @NotBlank(message = "Name cannot be empty")
    private String name;
    
    @NotBlank(message = "URL cannot be empty")
    private String url;
    
    @NotBlank(message = "Caption cannot be empty")
    private String caption;

    // Getters and Setters for everything
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }
    public String getCaption() { return caption; }
    public void setCaption(String caption) { this.caption = caption; }
}
