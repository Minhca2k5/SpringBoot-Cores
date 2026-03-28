package com.uet.aopdemo.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
public class LuvAopExpressions {
    @Pointcut("execution(* com.uet.aopdemo.dao.*.*(..))")
    public void forDaoPackage() {}

    @Pointcut("execution(* com.uet.aopdemo.dao.*.get*(..))")
    public void forDaoPackageGetters() {}

    @Pointcut("execution(* com.uet.aopdemo.dao.*.set*(..))")
    public void forDaoPackageSetters() {}

    @Pointcut("forDaoPackage() && !(forDaoPackageGetters() || forDaoPackageSetters())")
    public void forDaoPackageNoGettersAndSetters() {}
}
