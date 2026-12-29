package com.example.LibraryManagementSystem.Config;

import com.example.LibraryManagementSystem.Filters.JwtFilter;
import com.example.LibraryManagementSystem.Service.MyUserDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class Config {
    @Autowired
    private MyUserDetailService userDetailServices;
    @Autowired
    private JwtFilter jwtFilter;
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http){
        http
                .csrf(csrf->csrf.disable())
                .authorizeHttpRequests(request->request.requestMatchers("/csrf","/register","/login","/Borrow")
                        .permitAll().anyRequest().authenticated())
                .authenticationProvider(authenticationProvider())
                .httpBasic(Customizer.withDefaults())
                //// step 1 for jwt token Authentication
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();

    }
    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }
    @Bean
    AuthenticationProvider authenticationProvider(){
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailServices);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
//// idhar humne phle Authentication provider ka object banaya and then humne usme daoAuthentication provide ka use kia isme humne apni banai hui
         //// Myuserdetail service ka use kia hh isliye humne use inject kia
        //// ab ye Dao username varify karega ki give username password database ke userpassword se matvh krra hh ya nhi au
        //// aur given data chk krne ke liye he Myuserdetailservice ka use kia hh vo database se username paassword lake dega
    }
    @Bean
    //// jwt step 1
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config)throws Exception{
        return config.getAuthenticationManager();

    }
}
