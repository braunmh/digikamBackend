package org.braun.digikam.web.im;

import jakarta.inject.Inject;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Enumeration;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 *
 * @author mbraun
 */
@WebFilter(filterName = "securityFilter", urlPatterns = "/page/*")
public class SecurityFilter implements Filter {

    private static final Logger LOG = LogManager.getLogger();
    
    private String redirectTo;
    
    @Inject
    protected SessionUserBeanDk sessionUserBean;
    
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        redirectTo = filterConfig.getInitParameter("org.braun.security.redirectto");
        if (redirectTo != null && redirectTo.isBlank()) {
            redirectTo = null;
        }
    }

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain) throws IOException, ServletException {
        if (req instanceof HttpServletRequest request) {
            HttpServletResponse response = (HttpServletResponse) res;
            if ("true".equals(request.getParameter("logoff"))) {
                sessionUserBean.logoff();
            }
            if (!sessionUserBean.isInitialized()) {
                sessionUserBean.initialize(request);
            }
            if (sessionUserBean.isAuthenticated()) {
                chain.doFilter(req, res);
            } else {
                outHttpHeaders(request);
                String forwardUrl = (sessionUserBean.getOrigin()== null) 
                        ? request.getContextPath() + "/forcelogin"
                        : sessionUserBean.getServerRoot() + "/forcelogin";
                response.sendRedirect(forwardUrl);
            }
        } else {
            chain.doFilter(req, res);
        }

    }
    
    boolean isProtectedPath(String requestURI) {
        if (requestURI.endsWith("/login.xhtml") || requestURI.contains("/jakarta.faces.resource/")) {
            return false;
        }
        return requestURI.endsWith(".xhtml") || requestURI.endsWith("/digikam/");
    }
    
    private void outHttpHeaders(HttpServletRequest request) {
        Enumeration<String> en = request.getHeaderNames();
        while (en.hasMoreElements()) {
            String header = en.nextElement();
            LOG.info("{} : {}", header, request.getHeader(header));
        }
        
    }
}
