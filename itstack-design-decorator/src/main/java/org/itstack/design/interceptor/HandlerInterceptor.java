package org.itstack.design.interceptor;

public interface HandlerInterceptor {

    boolean preHandle(String request, String response, Object handler);

}
