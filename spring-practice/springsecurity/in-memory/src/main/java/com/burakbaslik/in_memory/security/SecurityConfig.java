package com.burakbaslik.in_memory.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.header.Header;

@Configuration
@EnableWebSecurity //Diyagramdaki security filter change uygulayamam
@EnableMethodSecurity //Controllerdaki methodları korur
public class SecurityConfig {
    //Basic authentication
    //Code çözmek için kullandığımız encoder
    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService users() {
        UserDetails user1 = User.builder()
                .username("fsk")
                .password(passwordEncoder().encode("pass"))
                .roles("USER")
                .build();

        UserDetails admin = User.builder()
                .username("burak")
                .password(passwordEncoder().encode("pass"))
                .roles("ADMIN")
                .build();

        return new InMemoryUserDetailsManager(user1, admin);
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity security) throws Exception {
        security
                .headers(x->x.frameOptions(HeadersConfigurer.FrameOptionsConfig::disable)) //Custom değerler gelmemesi için sileriz
                .csrf(AbstractHttpConfigurer::disable)
                .formLogin(AbstractHttpConfigurer::disable) //Bu sayede login formu çıkmıyor header ile yolluyoruz
                //Alttakilerin sıralaması önemli. Burada ilk public sonra authenticate tanımlaki bu sayede public kısımlara da girebilsinler
                .authorizeHttpRequests(x -> x.requestMatchers("/public/**","/auth/**").permitAll()) // permitall dediğim içiin kontorl etmeden girecek
                .authorizeHttpRequests(x -> x.requestMatchers("/private/user/**").hasRole("USER"))
                .authorizeHttpRequests(x -> x.requestMatchers("/private/admin/**").hasRole("ADMIN"))
                .authorizeHttpRequests(x -> x.anyRequest().authenticated()) // Yukarıdakiler dışındakileri authenticated et
                .httpBasic(Customizer.withDefaults());
        return security.build();
    }
}
