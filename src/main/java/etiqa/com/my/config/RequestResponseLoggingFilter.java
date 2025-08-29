package etiqa.com.my.config;


import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;

@Component
public class RequestResponseLoggingFilter implements Filter {

    private static final Logger log = LoggerFactory.getLogger(RequestResponseLoggingFilter.class);

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        // Log request details
        logRequest(req);

        // Continue with the filter chain
        chain.doFilter(request, response);

        // Log response details
        logResponse(res);
    }

    private void logRequest(HttpServletRequest request) {
        StringBuilder logMessage = new StringBuilder();
        logMessage.append("REQUEST: ")
                 .append(request.getMethod()).append(" ")
                 .append(request.getRequestURI());
        
        if (request.getQueryString() != null) {
            logMessage.append("?").append(request.getQueryString());
        }
        
        logMessage.append(" | Client: ").append(request.getRemoteAddr())
                 .append(" | Headers: ").append(getHeaders(request));
        
        log.info(logMessage.toString());
    }

    private void logResponse(HttpServletResponse response) {
        log.info("RESPONSE: Status={} | Headers={}", 
                 response.getStatus(), 
                 getResponseHeaders(response));
    }

    private Map<String, String> getHeaders(HttpServletRequest request) {
        Map<String, String> headersMap = new HashMap<>();
        Enumeration<String> headerNames = request.getHeaderNames();
        
        if (headerNames != null) {
            while (headerNames.hasMoreElements()) {
                String headerName = headerNames.nextElement();
                String headerValue = request.getHeader(headerName);
                headersMap.put(headerName, headerValue);
            }
        }
        return headersMap;
    }

    private Map<String, String> getResponseHeaders(HttpServletResponse response) {
        Map<String, String> headersMap = new HashMap<>();
        for (String headerName : response.getHeaderNames()) {
            headersMap.put(headerName, response.getHeader(headerName));
        }
        return headersMap;
    }

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // Initialization code if needed
    }

    @Override
    public void destroy() {
        // Cleanup code if needed
    }
}