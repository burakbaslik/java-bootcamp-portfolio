package com.burakbaslik.userLoginAndRegister.model;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class MyAppUserService implements UserDetailsService {
    @Autowired
    private MyAppUserRepository myAppUserRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<MyAppUser> myAppUser = myAppUserRepository.findByUsername(username);
        if(myAppUser.isPresent()){
            var appUser = myAppUser.get();
            return User.builder()
                    .username(appUser.getUsername())
                    .password(appUser.getPassword())
                    .build();
        }else{
            throw new UsernameNotFoundException("Username not found");
        }
    }
}
