package com.example.RecyclingApp.config;

import com.example.RecyclingApp.repository.MemberRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService(MemberRepository memberRepository){
        return new UserDetailsService() {
            @Override
            public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
                var member = memberRepository.findByEmailAddress(username)
                        .orElseThrow(() -> new UsernameNotFoundException("User not found" + username));
                return User.builder()
                        .username(username)
                        .password(member.getPassword())
                        .authorities(member.getAuthority()).build();
            }
        };
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
        http.authorizeHttpRequests(authorize -> authorize
                .requestMatchers("/recycling/community/edit","/recycling/community/create","/recycling/articles/update","/recycling/articles/list/**").authenticated()
                .requestMatchers("/recycling/articles/admin/list").hasAuthority("ROLE_ADMIN")
                .anyRequest().permitAll())
                .formLogin(form -> form
                        .loginPage("/recycling/articles/signin")
                        .loginProcessingUrl("/recycling/articles/signin")
                        .usernameParameter("emailAddress")
                        .defaultSuccessUrl("/recycling/index", true)
                        .permitAll())
                .logout(logout -> logout
                        .logoutUrl("/recycling/logout")
                        .logoutSuccessUrl("/recycling/index")
                        .permitAll()
                );
        return http.build();
    }

}
