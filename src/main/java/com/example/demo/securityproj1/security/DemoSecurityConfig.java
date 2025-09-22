package com.example.demo.securityproj1.security;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.jaas.memory.InMemoryConfiguration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.SecurityConfigurer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;

@Slf4j
@Configuration
public class DemoSecurityConfig {

//    @Bean
//    public InMemoryUserDetailsManager userDetailsManager()
//    {
//        UserDetails john = User.builder()
//                .username("john")
//                .password("{noop}test123")
//                .roles("EMPLOYEE")
//                .build();
//
//        UserDetails mary = User.builder()
//                .username("mary")
//                .password("{noop}test123")
//                .roles("EMPLOYEE", "MANAGER")   // Notice that Mary is both Employee and Manager, not just manager
//                .build();
//
//        UserDetails susan = User.builder()
//                .username("susan")
//                .password("{noop}test123")
//                .roles("EMPLOYEE", "MANAGER", "ADMIN")
//                .build();
//
//        return new InMemoryUserDetailsManager(john, mary, susan);
//    }

    @Bean
    public UserDetailsManager userDetailsManager(DataSource dataSource)     // Inject the DataSource, auto-configured by Spring Boot
    {
        //return new JdbcUserDetailsManager(dataSource);  // This tells Spring Security to use JDBC authentication with our data source.
        // After this it will automatically look into your DB for tables named "users" and "authorities".

        // ------------- // Above is the only line required if you are using tables named "users" and "authorities" with the schema Spring Security expects   ////
        // -------------- // To be able to use custom tables lets do below -

        JdbcUserDetailsManager jdbcUserDetailsManager = new JdbcUserDetailsManager(dataSource);

        // define query to retrieve user by username
        jdbcUserDetailsManager.setUsersByUsernameQuery("select user_id, pw, active from members where user_id=?");  // the =? means receiving it from the input

        // define a query to retrieve role by username
        jdbcUserDetailsManager.setAuthoritiesByUsernameQuery("select user_id, role from roles where user_id=?");

        return jdbcUserDetailsManager;
    }

//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
//        httpSecurity.authorizeHttpRequests(configurer->
//                configurer.
//                        requestMatchers("/", "/index.html", "employees/list").permitAll().
//                        requestMatchers(HttpMethod.GET, "/api/employees").hasRole("EMPLOYEE").
//                        requestMatchers(HttpMethod.GET, "/api/employees/**").hasRole("EMPLOYEE").
//                        requestMatchers(HttpMethod.POST, "/api/employees").hasRole("MANAGER").
//                        requestMatchers(HttpMethod.PUT, "/api/employees").hasRole("MANAGER").
//                        requestMatchers(HttpMethod.DELETE, "/api/employees/**").hasRole("ADMIN")
//                );
//
//        //Use basic auth
//        httpSecurity.httpBasic(Customizer.withDefaults());
//
//        //disable CSRF for rest apis
//        httpSecurity.csrf(csrf -> csrf.disable());
//
//        //return httpSecurity;  // this did not work. You must return a build()
//        return httpSecurity.build();
//    }

    // Temporarily allow everyone
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception
    {
        http.csrf().disable().authorizeHttpRequests(auth->auth.anyRequest().permitAll());
        return http.build();
    }
}
