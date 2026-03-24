package com.hemanth.SpringSecurity.service;

import com.hemanth.SpringSecurity.model.UserPrincipal;
import com.hemanth.SpringSecurity.repo.UserRepo;
import com.hemanth.SpringSecurity.repo.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailService implements UserDetailsService {
    @Autowired
    private UserRepo userRepo;


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        System.out.println("Login username: " + username);
        Users user = userRepo.findByUsername(username);

        System.out.println("DB username: " + user.getUsername());
        System.out.println("DB password: " + user.getPassword());
        if(user==null){
            System.out.println("User not found");
            throw new UsernameNotFoundException("User not found");
        }
        return new UserPrincipal(user);
    }
}
