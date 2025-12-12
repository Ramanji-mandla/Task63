package com.task63.core.models;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

@Model(adaptables = Resource.class, defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class Speaker {
    @ValueMapValue
    private String name;
    @ValueMapValue
    private String designation;
    @ValueMapValue
    private String badge;
    @ValueMapValue
    private String image;
    @ValueMapValue
    private String linkedin;
    @ValueMapValue
    private String bioLink;
    @ValueMapValue
    private String linkedinimage;

    public String getName() {
        return name;
    }

    public String getDesignation() {
        return designation;
    }

    public String getBadge() {
        return badge;
    }

    public String getImage() {
        return image;
    }

    public String getLinkedin() {
        return linkedin;
    }

    public String getBioLink() {
        return bioLink;
    }

    public String getLinkedinimage() {
        return linkedinimage;
    }
}
