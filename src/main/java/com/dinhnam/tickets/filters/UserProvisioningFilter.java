package com.dinhnam.tickets.filters;

import com.dinhnam.tickets.domain.entity.User;
import com.dinhnam.tickets.repositories.UserRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.UUID;

@Component
@RequiredArgsConstructor// tự động tạo contructor với tất cả final field
//OncePerRequestFilter chạy 1 lần cho mỗi request
public class UserProvisioningFilter extends OncePerRequestFilter {
    private  final UserRepository userRepository;
    @Override
    protected void doFilterInternal(
            //lấy thông tin từ req client gửi lên server
            HttpServletRequest request,
            //gửi dl phản hồi về client
            HttpServletResponse response,
            FilterChain filterChain) throws ServletException, IOException {
        //Authentication có thể chứa Principal(người dùng), roles, thông tin đăng nhập khác
        //lấy thông tin authentication từ Spring Security context
       Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

       if(authentication != null// có thông tin authentication(người dùng đã gửi token)
               && authentication.isAuthenticated()//Token hợp lệ được spring security xác thực
               && authentication.getPrincipal() instanceof Jwt jwt){//ktra principal có là 1 đối tượng kiểu Jwt ko nếu đúng tạo luôn biến jwt tương đương Jwt jwt = (Jwt) authentication.getPrincipal();
            //chuyển chuỗi sang uuid
           //jwt.getsubject lấy id trong token
           UUID keycloakId = UUID.fromString(jwt.getSubject());

           if(!userRepository.existsById(keycloakId)){
               User user = new User();
               user.setId(keycloakId);
               user.setName(jwt.getClaimAsString("preferred_username"));//tên của 1 claim tức là key trong JSON payload của token lưu username
               user.setEmail(jwt.getClaimAsString("email"));//tương tự trên
               userRepository.save(user);
           }
       }
       //gọi các filter tiếp theo trong chain
        // nếu không gọi thì req sẽ dùng lại ở filter hiện tại, controller không nhận req
       filterChain.doFilter(request, response);
    }


}
