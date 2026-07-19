package com.crio.xlido.entities;

public class Reply {
    
    private long user_id;
    private String contentString;

    public Reply(long user_id, String contentString) {
        this.user_id = user_id;
        this.contentString = contentString;
    }

    

    public Reply(long user_id) {
        this.user_id = user_id;
    }



    public long getUser_id() {
        return user_id;
    }

    public String getContentString() {
        return contentString;
    }

    

}
