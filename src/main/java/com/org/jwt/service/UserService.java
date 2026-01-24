package com.org.jwt.service;

import com.org.jwt.entity.User;
import com.org.jwt.request.LoginRequestDetails;
import com.org.jwt.request.RegisterUser;
import com.org.jwt.response.GlobalResponse;
import com.org.jwt.response.LoginResponse;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public interface UserService {

    public GlobalResponse<Object> registerUser(RegisterUser user);

    public LoginResponse login(LoginRequestDetails user);

    public List<User> fetchAllUsers();
}
