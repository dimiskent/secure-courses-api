package be.skenteridis.courses.security;

import be.skenteridis.courses.model.User;
import be.skenteridis.courses.repository.UserRepository;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;

@Component
public class JwtAuthorizationFilter implements Filter {
    private final UserRepository repository;
    private final JwtUtils jwtUtils;
    public JwtAuthorizationFilter(JwtUtils jwtUtils, UserRepository repository) {
        this.repository = repository;
        this.jwtUtils = jwtUtils;
    }


    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        String header = ((HttpServletRequest) servletRequest).getHeader("Authorization");

        if(header != null && header.startsWith("Bearer ")) {
            String token = header.substring(7);
            if (jwtUtils.isValid(token)) {
                User user = repository.findByEmail(jwtUtils.getSubject(token));
                if(user != null) {
                    SecurityContextHolder.getContext().setAuthentication(
                            new UsernamePasswordAuthenticationToken(
                                    user,
                                    null,
                                    List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole().name()))
                            )
                    );
                }
            }
        }

        filterChain.doFilter(servletRequest, servletResponse);
    }
}
