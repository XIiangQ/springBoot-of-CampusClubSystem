package cn.edu.cdcas;

import cn.edu.cdcas.entity.SysLog;
import cn.edu.cdcas.entity.User;
import cn.edu.cdcas.service.SysLogService;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpSession;
import java.time.LocalDateTime;

@Aspect
@Component
public class LogAspect {
    @Autowired
    private SysLogService sysLogService;

    @Around("@annotation(opLog)")
    public Object around(ProceedingJoinPoint joinPoint, OpLog opLog) throws Throwable {
        long start = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long cost = System.currentTimeMillis() - start;

        SysLog log = new SysLog();
        log.setOperation(opLog.value());
        log.setMethod(joinPoint.getSignature().toShortString());
        log.setCostTime(cost);
        log.setOpTime(LocalDateTime.now());

        ServletRequestAttributes attrs = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        String operator = "匿名";
        if (attrs != null) {
            HttpSession session = attrs.getRequest().getSession();
            User user = (User) session.getAttribute("loginUser");
            if (user != null) operator = user.getUsername();
        }
        log.setOperator(operator);
        sysLogService.save(log);
        return result;
    }
}