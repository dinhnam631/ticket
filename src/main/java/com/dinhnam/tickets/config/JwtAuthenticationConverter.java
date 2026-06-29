package com.dinhnam.tickets.config;

import org.jspecify.annotations.Nullable;
import org.springframework.core.convert.converter.Converter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
//chuyển jwt thành jwtauthentoken
public class JwtAuthenticationConverter implements Converter<Jwt, JwtAuthenticationToken> {
    @Override
    //được gọi sau khi xác thực jwt thành công
    public @Nullable JwtAuthenticationToken convert(Jwt jwt) {
       Collection<GrantedAuthority> authorities = extractAuthorities(jwt);
       return new JwtAuthenticationToken(jwt,authorities);
    }
    //đọc jwt lấy ds các roles
    private Collection<GrantedAuthority> extractAuthorities(Jwt jwt){
        //đọc claim tên real_access trong jwt
        Map<String, Object> realmAccess = jwt.getClaim("real_access");
        //kiểm tra có tồn tại có chứa khóa roles không
        if(null == realmAccess || !realmAccess.containsKey("roles")){
            return Collections.emptyList();
        }
        //dừng cảnh báo việc ép kiểu
        @SuppressWarnings("unchecked")
        //lấy giá trị của roles
        List<String> roles = (List<String>) realmAccess.get("roles");
        //chuyển list thành stream để xử lí
        return  roles.stream()
                .filter(role -> role.startsWith("ROLE_"))
                .map(SimpleGrantedAuthority::new)
                .collect(Collectors.toList());
    }
}
