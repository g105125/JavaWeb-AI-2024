package org.example.tlias.filter;


import io.jsonwebtoken.Claims;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.example.tlias.utils.CurrentHolder;
import org.example.tlias.utils.JwtUtils;

import java.io.IOException;

@Slf4j
@WebFilter(urlPatterns = "/*")
public class TokenFilter implements Filter {
    @Override
    public void doFilter(ServletRequest Request, ServletResponse Response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest request =(HttpServletRequest) Request;
        HttpServletResponse response=(HttpServletResponse) Response;
        String uri=request.getRequestURI();
        if(uri.contains("/login")){
            log.info("登录请求，放行");
            chain.doFilter(request,response);
            return;
        }
        String token=request.getHeader("token");
        if(token==null||token.isEmpty()){
            log.error("token为空,返回401");
            response.setStatus(401);
            return;
        }
        try{
            Claims claims=JwtUtils.parseJwt(token);
            CurrentHolder.setCurrentId(((Number)claims.get("id")).intValue());
        }
        catch(Exception e){
            log.error("token非法,返回401");
            response.setStatus(401);
            return;
        }
        log.info("token合法，已放行");
        chain.doFilter(request,response);
    }
}
