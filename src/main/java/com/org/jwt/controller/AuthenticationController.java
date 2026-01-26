package com.org.jwt.controller;

import com.org.jwt.entity.User;
import com.org.jwt.request.LoginRequestDetails;
import com.org.jwt.request.RegisterUser;
import com.org.jwt.response.GlobalResponse;
import com.org.jwt.response.LoginResponse;
import com.org.jwt.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/auth")
@Slf4j
public class AuthenticationController {

    @Autowired
    UserService userService;

    @GetMapping("/welcome")
    public String getMessage() {
        return "Hello";
    }


    @PostMapping("/registerUser")
    public ResponseEntity<GlobalResponse<Object>> registerUser(@RequestBody RegisterUser user) {
        log.info("register user.....");
        GlobalResponse<Object> objectGlobalResponse = userService.registerUser(user);
        return new ResponseEntity<>(objectGlobalResponse, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequestDetails user) {
        LoginResponse login = userService.login(user);
        return new ResponseEntity<>(login, HttpStatus.OK);
    }

    @GetMapping("/getAllUsers")
    public ResponseEntity<GlobalResponse<List<User>>> getAllUsers(){
        List<User> users = userService.fetchAllUsers();
        GlobalResponse<List<User>> listGlobalResponse = new GlobalResponse<>();
        listGlobalResponse.setData(users);
        listGlobalResponse.setMessage("Users data fetched successfully");
        listGlobalResponse.setHttpStatus(HttpStatus.OK.value());
        return ResponseEntity.ok(listGlobalResponse);
    }

}
