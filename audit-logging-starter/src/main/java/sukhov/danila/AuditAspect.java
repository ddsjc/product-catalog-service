package sukhov.danila;

import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@RequiredArgsConstructor
public class AuditAspect {
    private final AuditService auditService;

    @After("@annotation(auditAction)")
    public void logAudit(JoinPoint joinPoint, AuditAction auditAction) {
        String username = UserContext.getCurrentUser();
        if (username == null) username = "anonymous";
        auditService.log(username, auditAction.value());
    }
}
