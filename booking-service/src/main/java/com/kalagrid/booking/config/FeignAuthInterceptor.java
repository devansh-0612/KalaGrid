package com.kalagrid.booking.config;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

/**
 * Copies the caller's "Authorization: Bearer <jwt>" header onto every outgoing
 * Feign call, so user-service (which requires a JWT) accepts the request.
 */
@Component
public class FeignAuthInterceptor implements RequestInterceptor {

    @Override
    public void apply(RequestTemplate template) {

        // The incoming HTTP request being handled by this thread (null for
        // background threads such as the @Scheduled expiry job).
        ServletRequestAttributes attributes =
                (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();

        if (attributes == null) {
            return;
        }

        String authHeader =
                attributes.getRequest().getHeader(HttpHeaders.AUTHORIZATION);

        if (authHeader != null) {
            template.header(HttpHeaders.AUTHORIZATION, authHeader);
        }
    }
}
