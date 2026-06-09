package com.SpringSecurity.SpringSecurity.Controller;

import com.SpringSecurity.SpringSecurity.Userservice.AuthRequest;
import com.SpringSecurity.SpringSecurity.Userservice.JwtService;
import com.SpringSecurity.SpringSecurity.Userservice.UserEntity;
import com.SpringSecurity.SpringSecurity.Userservice.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Locale;

@RestController
@RequestMapping("/security")
public class ConrollerClass {

    @Autowired
   private UserRepository userRepository;
    @Autowired
   private PasswordEncoder passwordEncoder;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
     private JwtService jwtService;


  @GetMapping("/saveuser")
    public void saveuserandapssword( @RequestParam String username,
                                     @RequestParam String password,
                                      @RequestParam String role ){
      UserEntity entity = new UserEntity();
      entity.setUsername(username);
      entity.setPassword(passwordEncoder.encode(password));
      entity.setRole(role);
      userRepository.save(entity);

  }
   @PostMapping("/auth")
    public String authenticate(@RequestBody AuthRequest authRequest){
       Authentication authenticate = authenticationManager.authenticate(
               new UsernamePasswordAuthenticationToken(authRequest.getUsername(),
               authRequest.getPassword()));
       if(authenticate.isAuthenticated()){
           String role = authenticate
                   .getAuthorities()
                   .iterator().next()
                   .getAuthority().replace("ROLE_","");
           return jwtService.genrateToken(authRequest.getUsername(),role);

       }
       return null;
   }

}
