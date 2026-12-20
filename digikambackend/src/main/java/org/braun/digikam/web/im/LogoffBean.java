package org.braun.digikam.web.im;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.security.enterprise.SecurityContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpSession;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.braun.digikam.web.ui.BaseBean;

/**
 *
 * @author mbraun
 */
@Named("logoffBeanDk")
@RequestScoped
public class LogoffBean extends BaseBean {
    
    private static final Logger LOG = LogManager.getLogger();
    
//    @Inject
//    protected SessionUserBeanDk sessionUserBean;
//    

    public void logoff() {
        HttpSession session = getHttpRequestFromFacesContext().getSession(false);
        if (session != null) {
            session.invalidate();
        }
        try {
            getHttpRequestFromFacesContext().logout();
        } catch (ServletException e) {
            LOG.error(e.getMessage(), e);
        }
    }
    
}
