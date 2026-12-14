package com.example.IAM_SERVER.Realm.Logging.CreateRealmUsecaseLogging;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.stereotype.Component;

@Aspect
@Component
public class RealmRegistrationLoggingAspect {

    private static final Logger log =
            LoggerFactory.getLogger(RealmRegistrationLoggingAspect.class);

    @Before("@annotation(trackRealmRegistration)")
    public void logRegistrationStarted(JoinPoint joinPoint) {

        log.info(
                "Starting realm registration. method={}",
                joinPoint.getSignature().toShortString()
        );
    }

    @AfterReturning("@annotation(trackRealmRegistration)")
    public void logRegistrationSuccessful(JoinPoint joinPoint) {

        log.info(
                "Realm registered successfully. method={}",
                joinPoint.getSignature().toShortString()
        );
    }

    @AfterThrowing(
            pointcut = "@annotation(trackRealmRegistration)",
            throwing = "exception"
    )
    public void logRegistrationFailure(
            JoinPoint joinPoint,
            Throwable exception) {

        log.error(
                "Realm registration failed. method={}",
                joinPoint.getSignature().toShortString(),
                exception
        );
    }
}