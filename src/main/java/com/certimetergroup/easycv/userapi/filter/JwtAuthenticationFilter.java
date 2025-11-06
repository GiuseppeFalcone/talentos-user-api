package com.certimetergroup.easycv.userapi.filter;

import com.certimetergroup.easycv.commons.enumeration.ResponseEnum;
import com.certimetergroup.easycv.commons.exception.FailureException;
import com.certimetergroup.easycv.commons.response.dto.user.UserDto;
import com.certimetergroup.easycv.commons.utility.HttpHeaderUtil;
import com.certimetergroup.easycv.userapi.context.RequestContext;
import com.certimetergroup.easycv.userapi.service.JwtService;
import com.certimetergroup.easycv.userapi.service.UserService;
import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;

import java.util.Optional;
import java.util.Set;

@Order(1)
@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private final JwtService jwtService;
    private final UserService userService;
    private final RequestContext requestContext;
    private final HandlerExceptionResolver handlerExceptionResolver;
    private final Set<String> excludedPaths = Set.of( "/api/auth", "/api/user-api/docs");

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) {
        try {
            String accessToken = HttpHeaderUtil.sanitizeAccessToken(request.getHeader("Authorization"));

            if (jwtService.isAccessTokenExpired(accessToken))
                throw new FailureException(ResponseEnum.JWT_EXPIRED);
            Optional<UserDto> optionalUserDto = userService.getUser(Long.decode(jwtService.getClaimFromAccessToken(accessToken, Claims.SUBJECT, String.class)));
            if (optionalUserDto.isEmpty())
                throw new FailureException(ResponseEnum.NOT_FOUND);

            requestContext.setUserId(optionalUserDto.get().getUserId());
            requestContext.setManagerId(optionalUserDto.get().getManagerId());
            requestContext.setEmployeeIds(optionalUserDto.get().getEmployeeIds());
            requestContext.setUserRole(optionalUserDto.get().getRole());
            requestContext.setAccessToken(accessToken);

            filterChain.doFilter(request, response);
        } catch (Exception exception) {
            handlerExceptionResolver.resolveException(request, response, null, exception);
        }
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String path = request.getRequestURI();
        return excludedPaths.stream().anyMatch(path::startsWith);
    }
}
