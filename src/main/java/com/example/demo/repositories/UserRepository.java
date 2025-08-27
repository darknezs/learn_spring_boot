package com.example.demo.repositories;

import com.example.demo.models.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UserRepository {
    // list user array

    private List<User> users = new ArrayList<>(
            List.of(
                    new User("1","alice","alice@alice.com"),
                    new User("2","alice2","alice@alice2.com"),
                    new User("3","alice3","alice@alice3.com")
            )
    );

    public List<User> getUsers(){
        return users;
    }

    public void addUser(User user){
        users.add(user);
    }

    public void editUser(User user){
        for (int i = 0; i < users.size(); i++) {
            if(users.get(i).getId().equals(user.getId())){
                users.set(i,user);
                return;
            }
        }
    }

    public void removeUser(User user){
        users.remove(user);
    }
}
