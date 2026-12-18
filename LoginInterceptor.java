package cn.edu.cdcas.interceptor;

import cn.edu.cdcas.entity.User;
import org.springframework.web.servlet.HandlerInterceptor;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class LoginInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("loginUser");
        if (user == null) {
            String uri = request.getRequestURI();
            if (uri.startsWith("/api/")) {
                response.setContentType("application/json;charset=UTF-8");
                response.getWriter().write("{\"code\":401,\"msg\":\"未登录\"}");
            } else {
                response.sendRedirect("/login.html");
            }
            return false;
        }
        if (request.getRequestURI().startsWith("/admin") || request.getRequestURI().startsWith("/api/admin")) {
            if (!"ADMIN".equals(user.getRole())) {
                response.setContentType("application/json;charset=UTF-8");
                response.getWriter().write("{\"code\":403,\"msg\":\"无管理员权限\"}");
                return false;
            }
        }
        return true;
    }
}