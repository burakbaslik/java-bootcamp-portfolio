package com.example.obssweektwo.PartThree.MVCOrnek;

import java.util.ArrayList;
import java.util.List;

public class UserService {
    private final List<User> users = new ArrayList<>();
    public UserService(){
        users.add(new User("Ali","Veli"));
        users.add(new User("Ali","Veli"));
        users.add(new User("Ali","Veli"));
    }

    public List<User> getUsers(){
        return users;
    }
}
