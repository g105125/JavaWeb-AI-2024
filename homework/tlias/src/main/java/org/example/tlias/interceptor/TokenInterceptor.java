package org.example.tlias.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.example.tlias.utils.JwtUtils;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Slf4j
@Component
public class TokenInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String uri=request.getRequestURI();
        if(uri.contains("/login")){
            log.info("登录请求，放行");
            return true;
        }
        String token=request.getHeader("token");
        if(token==null||token.isEmpty()){
            log.error("token为空,返回401");
            response.setStatus(401);
            return false;
        }
        try{
            JwtUtils.parseJwt(token);
        }
        catch(Exception e){
            log.error("token非法,返回401");
            response.setStatus(401);
            return false;
        }
        log.info("token合法，已放行");
        return true;
    }
}
