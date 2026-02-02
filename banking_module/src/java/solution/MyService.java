package solution;

import javax.annotation.Resource;
import javax.annotation.security.DeclareRoles;
import javax.annotation.security.RolesAllowed;
import javax.ejb.SessionContext;
import javax.ejb.Stateless;

@Stateless
@DeclareRoles({"admin", "user"})
public class MyService implements MyServiceLocal {

    @Resource
    private SessionContext ctx;

    @RolesAllowed("admin")
    @Override
    public void checkUser() {
        String username = ctx.getCallerPrincipal().getName();
        System.out.println("Đang đăng nhập: " + username);

        if (ctx.isCallerInRole("admin"))
            System.out.println("User là admin ✅");
        else
            System.out.println("User KHÔNG phải admin ❌");
    }
}
