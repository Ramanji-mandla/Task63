package com.task63.core.models;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ChildResource;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

import javax.inject.Inject;
import java.util.List;

@Model(adaptables = Resource.class,
       defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class SpeakersModel {

    @ValueMapValue
    private String eventSpeakers;

    @ChildResource
    private List<Speaker> speakersMulitfield;


    public String getEventSpeakers() {
        return eventSpeakers;
    }


    public List<Speaker> getSpeakersMulitfield() {
        return speakersMulitfield;
    }

    
}
