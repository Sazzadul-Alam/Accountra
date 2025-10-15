package com.datasoft.ledgerLogic.server.commons.config;


import com.datasoft.mfs.oauth2resourceserver.config.ResourceServerConfiguration;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.oauth2.provider.error.OAuth2AccessDeniedHandler;

@Configuration
public class ApplicationResourceServerConfig extends ResourceServerConfiguration {


    @Override
    public void configure(HttpSecurity http) throws Exception {
        http.authorizeRequests().antMatchers("/assessment/download/**", "/user/forgetPassword/**", "/file/zipDownload/**","/topic/**").permitAll()
                .antMatchers("/v2/api-docs", "/configuration/**", "/swagger-resources/**", "/swagger-ui.html", "/webjars/**", "/api-docs/**").permitAll()
                .antMatchers("/**").authenticated().and().exceptionHandling().accessDeniedHandler(new OAuth2AccessDeniedHandler());
    }

//    @Override
//    public void configure(HttpSecurity http) throws Exception {
//        http
//                .authorizeRequests().anyRequest().authenticated();
////                .antMatchers("/auth/passwordChange").hasAnyRole("PASS", "USER")
////                .antMatchers("/auth/checkUserPin").hasAnyRole("PASS", "USER")
//////				.antMatchers("/auth/wrongPin").hasAnyRole("USER")
////                .antMatchers("/auth/**").permitAll()
////                .antMatchers("/home").permitAll()
////                .antMatchers("/userAccount/**").fullyAuthenticated()
////                .antMatchers("/**").authenticated()
////                .antMatchers("/**").hasAnyRole("USER")
////				.and().exceptionHandling().accessDeniedHandler(new OAuth2AccessDeniedHandler())
//        ;
//
//
////		http
////				.csrf().disable()/*.authorizeRequests() // .antMatchers().permitAll().and()
////				//.requestMatchers().antMatchers("/**")
////				.and()*/.authorizeRequests().am
////				.antMatchers("/auth/**")
////				.permitAll()
////				.antMatchers("/userAccount/**")
////				.hasRole("USER")
////				.antMatchers("/enumTypes/**")
////				.hasRole("USER")
////				.antMatchers("/transactions/**")
////				.hasRole("USER")
//////				.anyRequest().authenticated()
//////				.and().exceptionHandling().accessDeniedHandler(new OAuth2AccessDeniedHandler())
////		;
//    }
}
