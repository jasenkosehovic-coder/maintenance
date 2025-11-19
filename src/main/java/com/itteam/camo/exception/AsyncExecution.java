package com.itteam.camo.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.interceptor.AsyncUncaughtExceptionHandler;

import java.lang.reflect.Method;

public class AsyncExecution implements AsyncUncaughtExceptionHandler {
    private static final Logger LOG = LoggerFactory.getLogger(AsyncExecution.class);

    @Override
    public void handleUncaughtException(Throwable ex, Method method, Object... params) {
        LOG.error("Unexpected asynchronous exception at : "
                + method.getDeclaringClass().getName() + "." + method.getName(), ex);
    }
}
