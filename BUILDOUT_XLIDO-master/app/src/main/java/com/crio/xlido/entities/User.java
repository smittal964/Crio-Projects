package com.crio.xlido.entities;

public class User {
    private final String email;
    private final String password;
    private Long id;

    

    public User(String email,String password){
        this.email=email;
        this.password=password;
    }


    public User(Long id, User user){
        this.id=id;
        this.email=user.email;
        this.password=user.password;
        
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    

    public String getPassword() {
        return password;
    }

    

    
    
}
