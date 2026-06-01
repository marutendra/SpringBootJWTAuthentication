package com.SpringSecurity.SpringSecurity.Controller;

import com.SpringSecurity.SpringSecurity.Userservice.UserEntity;
import com.SpringSecurity.SpringSecurity.Userservice.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/security")
public class ConrollerClass {

    @Autowired
   private UserRepository userRepository;
    @Autowired
   private PasswordEncoder passwordEncoder;

  @GetMapping("/saveuser")
    public void saveuserandapssword( @RequestParam String username,
                                     @RequestParam String password){
      UserEntity entity = new UserEntity();
      entity.setUsername(username);
      entity.setPassword(passwordEncoder.encode(password));
      userRepository.save(entity);

  }
    @GetMapping("/new")
    public String gett(){
        return "hey auth!!";
    }

}
