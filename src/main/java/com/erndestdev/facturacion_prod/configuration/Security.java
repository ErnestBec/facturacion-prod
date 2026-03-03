package com.erndestdev.facturacion_prod.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class Security {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity httpSecurity) throws Exception{
        //Nos ayuda anular la configuración estandar de spring y la desactiva para los endpoints
        httpSecurity.csrf(
                csrf -> csrf.disable()
        ).authorizeHttpRequests(
                (auth)->{
                    //COn esta sentencia decimos que todos los endpoints de productos estaran libres
                    auth.requestMatchers("/api/v1/products/**").permitAll()
                            //COn esta setencia decimos que todos los diferentes a productos, estaran con autenticacion vbasica
                            .anyRequest().authenticated();
                    //Esta sentencia nos da libertad de acceder a cualquier endpoint sin seguridad
                    //auth.anyRequest().authenticated();
                }
        ).httpBasic(Customizer.withDefaults());

        return httpSecurity.build();
    }
}
