package vn.f19.contrast.config;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class KeycloakAspect {

    @Autowired
    private ApplicationContext context;

    @Around("execution(* org.keycloak.admin.client.Keycloak.*(..))")
    public Object handleKeycloakCall(ProceedingJoinPoint joinPoint) throws Throwable {
        try {
            return joinPoint.proceed();
        } catch (Exception e) {
            if (e.getMessage() != null && e.getMessage().contains("401")) {
                System.out.println("Keycloak session expired, automatically reconnecting...");
                // Force Spring to create a new Keycloak instance
                context.getBean(KeycloakConfig.KeycloakFactoryBean.class).destroy();
                // Retry with the new instance
                return joinPoint.proceed();
            }
            throw e;
        }
    }
} 