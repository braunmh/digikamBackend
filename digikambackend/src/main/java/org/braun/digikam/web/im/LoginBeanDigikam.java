package org.braun.digikam.web.im;

import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.security.enterprise.AuthenticationStatus;
import jakarta.security.enterprise.SecurityContext;
import jakarta.security.enterprise.authentication.mechanism.http.AuthenticationParameters;
import jakarta.security.enterprise.credential.Credential;
import jakarta.security.enterprise.credential.Password;
import jakarta.security.enterprise.credential.UsernamePasswordCredential;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.constraints.NotNull;
import java.util.HashSet;
import java.util.Set;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.braun.digikam.web.ui.BaseBean;

/**
 *
 * @author mbraun
 */
@Named
@RequestScoped
public class LoginBeanDigikam extends BaseBean  {

    private static final Logger LOG = LogManager.getLogger();
    
    @Inject
    private SecurityContext securityContext;

    @Inject
    private SessionUserBeanDk sessionUserBean;
    
    @NotNull private String username;

    @NotNull private String password;

    public void login() {
        if (StringUtils.isBlank(username) || StringUtils.isBlank(password)) {
            addErrorMessage(username, "Benutzerkennung und Passwort müssen angegeben werden");
            return;
        }
        Credential credential = new UsernamePasswordCredential(
          username, new Password(password));
        try {
        AuthenticationStatus status = securityContext
          .authenticate(
            getHttpRequestFromFacesContext(),
            getHttpResponseFromFacesContext(),
            withParams(credential));
        switch (status) {
            case SEND_FAILURE ->  {
                addErrorMessage(username, "Benutzerkennung oder Passwort sind falsch.");
            }   
            case SUCCESS -> {
                initUser(getHttpRequestFromFacesContext());
            }
            case SEND_CONTINUE -> {
                initUser(getHttpRequestFromFacesContext());
            }
            default -> {
                LOG.info("Unhandeled AuthenticationStatus {}", status );
            }
        }
        } catch (Exception e) {
            LOG.error("Exception doing Login {}", e.getMessage());
            addErrorMessage(null, e.getMessage());
        }
    }
     
    private void initUser(HttpServletRequest request) {
        if (securityContext.getCallerPrincipal() == null) {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Bitte versuchen Sie es noch einmal", "Bitte versuchen Sie es noch einmal"));
            return;
        }
        securityContext.getCallerPrincipal().getName();
        Set<String> groups = new HashSet<>();
        if (securityContext.isCallerInRole("admin")) {
            groups.add("admin");
        }
        groups.add("user");
        sessionUserBean.setOrigin(request.getHeader("Origin"));
        sessionUserBean.authenticate(username, groups);
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Sie wurden angemeldet. Sie können den Dialog schliessen.", "Sie wurden angemeldet. Sie können den Dialog schliessen."));
    }

    private AuthenticationParameters withParams(Credential credential) {
         return new  AuthenticationParameters().credential(credential);
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    
}