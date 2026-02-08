/*package com.example.obssweektwo.PartFour.FilterCase;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebFilter("/*")
public class CookieValidationFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        Cookie[] cookies = httpRequest.getCookies();

        if (cookies == null || cookies.length != 2) {
            httpResponse.sendError(HttpServletResponse.SC_FORBIDDEN, "Exactly two cookies (test1 and test2) required.");
            return;
        }

        boolean hasTest1 = false;
        boolean hasTest2 = false;

        for (Cookie cookie : cookies) {
            if ("test1".equals(cookie.getName())) {
                hasTest1 = true;
            } else if ("test2".equals(cookie.getName())) {
                hasTest2 = true;
            } else {
                // Found an unexpected cookie
                httpResponse.sendError(HttpServletResponse.SC_FORBIDDEN, "Unexpected cookie found.");
                return;
            }
        }

        if (hasTest1 && hasTest2) {
            chain.doFilter(request, response); // All good
        } else {
            httpResponse.sendError(HttpServletResponse.SC_FORBIDDEN, "Missing required cookies.");
        }
    }
}*/
