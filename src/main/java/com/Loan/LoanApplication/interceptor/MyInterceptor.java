package com.Loan.LoanApplication.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import java.io.PrintWriter;
import java.time.LocalDateTime;

public class MyInterceptor implements HandlerInterceptor {
    private static final String DEFAULT_TOKEN = "Bearer test-token";


    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // ===== 1. Logging =====
        String method = request.getMethod();
        String uri = request.getRequestURI();
        String ip = request.getRemoteAddr();
        System.out.println("[LOG] Request - " + method + " " + uri + " from IP: " + ip);

        // ===== 2. Audit Trail =====
        System.out.println("[AUDIT] Accessed: " + uri + " at " + LocalDateTime.now());

        // ===== 3. Performance Monitoring =====
        request.setAttribute("startTime", System.currentTimeMillis());

        // =====  4. Authorization =====
        String token = request.getHeader("Authorization");
        if (token == null || !token.equals(DEFAULT_TOKEN)) {
            System.out.println(" [AUTH] Unauthorized access attempt!");

            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json");
            PrintWriter out = response.getWriter();
            out.write("{\"error\":\"Unauthorized. Missing or invalid token.\"}");
            out.flush();
            return false;
        }

        return true;
    }

    // Called AFTER controller method and BEFORE response is rendered
    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response,
                           Object handler, ModelAndView modelAndView) throws Exception {
        // =====  5. Response Modification =====
        response.addHeader("X-App-Interceptor", "Active");
        response.addHeader("X-Processed-By", "MyInterceptor");

        System.out.println(" [POST HANDLE] Headers added to response.");
    }

    // Called AFTER entire request is completed
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response,
                                Object handler, Exception ex) throws Exception {
        // =====  6. Performance Monitoring =====
        long startTime = (Long) request.getAttribute("startTime");
        long totalTime = System.currentTimeMillis() - startTime;
        System.out.println(" [PERF] Request to " + request.getRequestURI() + " took " + totalTime + " ms");

        // =====  Exception Logging =====
        if (ex != null) {
            System.out.println(" [EXCEPTION] " + ex.getMessage());
            ex.printStackTrace();
        } else {
            System.out.println(" [AFTER COMPLETION] Request completed successfully.");
        }
    }
}
