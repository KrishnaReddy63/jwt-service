package com.org.jwt.serviceImpl;

import com.org.jwt.entity.User;
import com.org.jwt.entity.UserRole;
import com.org.jwt.repository.UserRepository;
import com.org.jwt.request.LoginRequestDetails;
import com.org.jwt.request.RegisterUser;
import com.org.jwt.response.GlobalResponse;
import com.org.jwt.response.LoginResponse;
import com.org.jwt.service.JwtService;
import com.org.jwt.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    UserRepository userRepository;

    @Autowired
    JwtService jwtService;

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    PasswordEncoder passwordEncoder;


    @Override
    public GlobalResponse<Object> registerUser(RegisterUser user) {

        if (user.getEmail() != null) {
            Optional<User> byEmail = userRepository.findByEmail(user.getEmail());
            if (byEmail.isPresent()) {
                GlobalResponse<Object> objectGlobalResponse = new GlobalResponse<>();
                objectGlobalResponse.setMessage("User already registered with this Email : " + user.getEmail());
                objectGlobalResponse.setHttpStatus(HttpStatus.BAD_REQUEST.value());
                return objectGlobalResponse;
            }
        }
        User user1 = new User();
        user1.setFullName(user.getName());
        user1.setEmail(user.getEmail());
        user1.setPassword(passwordEncoder.encode(user.getPassword()));
        user1.setMobileNo(user.getMobileNo());
        user1.setRole(UserRole.valueOf(user.getRole()));
        user1.setAddress(user.getAddress());
        GlobalResponse<Object> objectGlobalResponse = new GlobalResponse<>();
        objectGlobalResponse.setMessage("User registered successfully");
        objectGlobalResponse.setHttpStatus(HttpStatus.OK.value());
        objectGlobalResponse.setData(userRepository.save(user1));
        return objectGlobalResponse;
    }

    @Override
    public LoginResponse login(LoginRequestDetails user) {
        Authentication authenticate = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user.getEmail(), user.getPassword()));
        if(authenticate.isAuthenticated()) {
            Optional<User> byEmail = userRepository.findByEmail(user.getEmail());
            if (byEmail.isPresent()) {
                String token = jwtService.generateToken(byEmail.get());
                LoginResponse response = new LoginResponse();
                response.setToken(token);
                response.setExpirationTime(jwtService.getJwtExpiration());
                return response;
            }
        }
        return new LoginResponse("UserNotFound", null);
    }

    @Override
    public List<User> fetchAllUsers() {
        List<User> users = new ArrayList<>();
        users.addAll(userRepository.findAll());
        return users;
    }
}
