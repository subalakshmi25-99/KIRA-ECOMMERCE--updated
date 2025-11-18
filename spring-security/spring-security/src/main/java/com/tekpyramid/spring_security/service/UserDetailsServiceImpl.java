package com.tekpyramid.spring_security.service;


import com.tekpyramid.spring_security.entity.AppUser;
import com.tekpyramid.spring_security.repository.AppUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final AppUserRepository appUserRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        AppUser appUser=appUserRepository.findById(username).orElseThrow(()-> new UsernameNotFoundException("username not found"));

        return new User(
                appUser.getUsername(),
                appUser.getPassword(),
                appUser.getRoles()
                        .stream()
                        .map(r->new SimpleGrantedAuthority(r.getRoleName()))
                        .collect(Collectors.toList())
        );
    }

}
