package com.example.contactmanager;

public class Contact {
    private String name;
    private String phone;
    private String email;
    private String avatarUri;


    public Contact(String name, String phone, String email, String avatarUri) {
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.avatarUri = avatarUri;
    }

  
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }

    public String getAvatarUri() { return avatarUri; }
}