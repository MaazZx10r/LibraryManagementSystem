package com.example.LibraryManagementSystem.Service;

import com.example.LibraryManagementSystem.Model.Members;
import com.example.LibraryManagementSystem.Repository.MembersRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MembersService {
    @Autowired
    MembersRepo repo;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    AuthenticationManager auth;
    @Autowired
    jwtService jwt;

    public Members register(Members members) {
        members.setPassword(passwordEncoder.encode(members.getPassword()));
        return repo.save(members);
    }

    public List<Members> members() {
        return repo.findAll();
    }

    public Members getById(int id) {
        return repo.findById(id).orElse(null);
    }

    public void DeleteById(int id) {
         repo.deleteById(id);
    }

    public String verify(Members members) {
        Authentication authentication =
                auth.authenticate(new UsernamePasswordAuthenticationToken(members.getUsername(),members.getPassword()));
        if (authentication.isAuthenticated()){
            return jwt.generateToken(authentication.getName()) ;
        }else {
            return "fail";
        }
    }
}
