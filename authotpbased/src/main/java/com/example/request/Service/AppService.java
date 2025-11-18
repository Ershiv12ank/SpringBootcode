package com.example.request.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.request.Repository.AppRepository;
import com.example.request.entity.AppUser;

@Service
public class AppService {

    @Autowired
    private AppRepository repo;

    public AppUser register(AppUser user) {
        return repo.save(user);
    }

    public AppUser getByName(String name) {
        List<AppUser> users = repo.findByName(name);

        if (users == null || users.isEmpty()) {
            return null; // no user found
        }

        // pick first user
        return users.get(0);
    }

}
