package org.braun.digikam.web.ui;

import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ActionEvent;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.io.Serializable;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.braun.digikam.backend.CameraFactory;
import org.braun.digikam.backend.CreatorFactory;
import org.braun.digikam.backend.NodeFactory;
import org.braun.digikam.backend.StatusFactory;
import org.braun.digikam.backend.ejb.HouseKeepingFacade;
import org.braun.digikam.backend.dao.ImageCopyrightDao;
import org.braun.digikam.backend.dao.ImageMetadataDao;
import org.braun.digikam.backend.dao.TagsDao;
import org.braun.digikam.backend.model.Statistic;
import org.braun.digikam.common.LabelResourceBundle;
import org.omnifaces.cdi.ViewScoped;

/**
 *
 * @author mbraun
 */
@Named("adminBeanDk")
@ViewScoped
public class AdminBeanDk implements Serializable {
    
    private static final Logger LOG = LogManager.getLogger();
    
    private Statistic statistics;
    
    @Inject
    private HouseKeepingFacade houseKeepingFacade;
    
    @Inject
    private ImageCopyrightDao imageCopyrightFacade;
    
    @Inject private ImageMetadataDao imageMetadatafacade;
    
    @Inject private TagsDao tagsFacade;
    
    public boolean isBusy() {
        return StatusFactory.getInstance().getTumbnailGenerationStatus();
    }
    
    public String generate() {
        if (StatusFactory.getInstance().getTumbnailGenerationStatus()) {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Der Prozess ist bereits angestossen.", "Der Prozess ist bereits angestossen."));
        } else {
            houseKeepingFacade.generateTumbnailsTagImages();
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Der Prozess wurde angestossen.", "Der Prozess wurde angestossen."));
        }
        return "/page/admin/generate.xhtml";
    }
    
    public void refreshCaches() {
        CreatorFactory.getInstance().refresh(imageCopyrightFacade.findAllCreators());
        CameraFactory.getInstance().refresh(imageMetadatafacade.findAllCameras());
        NodeFactory.getInstance().refresh(tagsFacade.findAll());
        
        // Implicit refresh in case resourceBundle has changes
        LabelResourceBundle labelResourceBundle = new LabelResourceBundle();
        labelResourceBundle.refresh();
    }

    public Statistic getStatistics() {
        if (statistics == null) {
            statistics = houseKeepingFacade.getStatistics();
        }
        return statistics;
    }
    
    private HttpServletRequest getHttpRequestFromFacesContext()  {
        return (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
    }
     
    private HttpServletResponse getHttpResponseFromFacesContext()  {
        return (HttpServletResponse) FacesContext.getCurrentInstance().getExternalContext().getResponse();
    }
    
}
