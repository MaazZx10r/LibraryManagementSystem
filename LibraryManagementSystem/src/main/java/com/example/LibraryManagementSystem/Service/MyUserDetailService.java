package com.example.LibraryManagementSystem.Service;

import com.example.LibraryManagementSystem.Model.Members;
import com.example.LibraryManagementSystem.Repository.MembersRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.nio.file.attribute.UserPrincipal;

@Service
public class MyUserDetailService implements UserDetailsService  {
    @Autowired
    private MembersRepo repo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Members members = repo.findByUsername(username);
        if (members==null){
            System.out.println("Member NOt found");
            throw new UsernameNotFoundException("Member NOt found");
        }
        return new MemberPrincipal(members);
    }
    //// Humne ye class isliye banai hh taki ye data base se har ek username aur password lake confug ke daoauthentication provider ko laake
    //// de and vo chk kre database me koi given username and password wala use hh ya nahi


}
