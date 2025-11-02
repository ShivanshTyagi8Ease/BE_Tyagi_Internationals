package com.tyagi.tyagiinternationals.service;


import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.tyagi.tyagiinternationals.exception.UserAlreadyExistsException;
import com.tyagi.tyagiinternationals.model.Role;
import com.tyagi.tyagiinternationals.model.User;
import com.tyagi.tyagiinternationals.repository.RoleRepository;
import com.tyagi.tyagiinternationals.repository.UserRepository;

import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService implements IUserService {
  private final UserRepository userRepository;	
  private final PasswordEncoder passwordEncoder;
  private final RoleRepository roleRepository;

  
@Override
public User registerUser(User user) {
    if (userRepository.existsByEmail(user.getEmail())){
        throw new UserAlreadyExistsException(user.getEmail() + " Email already exists");
    }
    if (userRepository.existsByAadhaar(user.getAadhaar())){
        throw new UserAlreadyExistsException(user.getAadhaar() + " Aadhaar already exists");
    }
    if (userRepository.existsByPhone(user.getPhone())){
        throw new UserAlreadyExistsException(user.getPhone() + " Phone already exists");
    }
    user.setPassword(passwordEncoder.encode(user.getPassword()));
    System.out.println(user.getPassword());
    Role userRole = roleRepository.findByName("ROLE_USER").get();
    user.setRoles(Collections.singletonList(userRole));
    return userRepository.save(user);
}
@Override
public List<User> getUsers() {
    return userRepository.findAll();
}

@Transactional
@Override
public void deleteUser(String email) {
    User theUser = getUser(email);
    if (theUser != null){
        userRepository.deleteByEmail(email);
    }

}

@Override
public User getUser(String email) 
{
    return userRepository.findByEmail(email)
            .orElseThrow(() -> new UsernameNotFoundException("User not found"));
   }
}