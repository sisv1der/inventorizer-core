package ru.yarigo.inventorizer.core.aop;

import org.aspectj.lang.annotation.Pointcut;

public class Pointcuts {
    @Pointcut("@within(org.springframework.web.bind.annotation.RestController)")
    public void allRestControllerMethods() {}

    @Pointcut("@within(org.springframework.stereotype.Service)")
    public void allServiceMethods() {}
}
