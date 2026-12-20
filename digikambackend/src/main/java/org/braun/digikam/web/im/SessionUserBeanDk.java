package org.braun.digikam.web.im;

import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import jakarta.servlet.http.HttpServletRequest;
import java.io.Serializable;
import java.util.Map;
import java.util.Set;
import org.omnifaces.util.Servlets;

/**
 *
 * @author mbraun
 */
@Named(value = "sessionUserBeanDk")
@SessionScoped
public class SessionUserBeanDk implements Serializable {
    
    private boolean initialized;
    
    private boolean authenticated;
    
    private String remoteIpAddress;
    
    private String origin;
    
    private String contextPath;
    
    private String username;
    
    private Set<String> groups;
    
    int innerWidth;
    int innerHeight;
    
    int imageWidth;

    public int getInnerWidth() {
        return innerWidth;
    }

    public void setInnerWidth(int innerWidth) {
        this.innerWidth = innerWidth;
    }

    public int getInnerHeight() {
        return innerHeight;
    }

    public void setInnerHeight(int innerHeight) {
        this.innerHeight = innerHeight;
    }
    
    public void setWidthHeight() {
        Map<String, String> params = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap();
        innerWidth = getIntValue(params.getOrDefault("innerWidth", "0"));
        innerHeight = getIntValue(params.getOrDefault("innerHeight", "0"));
        imageWidth =  (innerWidth > 620) ? 600 : innerWidth -20;
    }
    
    public int getImageWidth() {
        return imageWidth;
    }
    
    private int getIntValue(String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    public boolean isInitialized() {
        return initialized;
    }

    public void logoff() {
        this.initialized = false;
        this.authenticated = false;
        contextPath = null;
        remoteIpAddress = null;
        origin = null;
    }
    
    public void initialize(HttpServletRequest request) {
        remoteIpAddress = Servlets.getRemoteAddr(request); 
        origin = Servlets.getReferrer(request);
        contextPath = "/" + getContextPath(Servlets.getRequestURIWithQueryString(request)) + "/";
        initialized = true;
    }
    
    public void authenticate (String username, Set<String> groups) {
        authenticated = true;
        this.username = username;
        this.groups = groups;
    }
    
    public boolean isLocalUser() {
        return remoteIpAddress != null && remoteIpAddress.startsWith("192.168");
    }

    public boolean isAuthenticated() {
        return authenticated || isLocalUser();
    }
    
    private String getContextPath(String queryString) {
        if (queryString == null) {
            return null;
        }
        for (String v : queryString.split("/")) {
            if (v != null && v.length() > 0) {
                return v;
            }
        }
        return null;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public String getOrigin() {
        return origin;
    }

    public String getServerRoot() {
        return origin + contextPath;
    }

    public String getUsername() {
        return username;
    }

    public Set<String> getGroups() {
        return groups;
    }
   
}
