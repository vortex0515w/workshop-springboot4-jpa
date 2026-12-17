package com.educandoweb.maxvendas.resource;

import com.educandoweb.maxvendas.entities.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/users")
public class UserResource {

    @GetMapping
    public ResponseEntity<User> findall (){
        User u = new User("maria@mail.com", "maria", 1L, "Maria", "12345");
        return ResponseEntity.ok().body(u);
    }
}

