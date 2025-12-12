package com.task63.core.models;

import com.adobe.cq.dam.cfm.ContentElement;
import com.adobe.cq.dam.cfm.ContentFragment;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.api.resource.ResourceResolver;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

import javax.inject.Inject;

@Model(
        adaptables = SlingHttpServletRequest.class,
        defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
public class FragmentSelectorModel {

    @ValueMapValue
    private String fragmentType;

    @ValueMapValue
    private String cfPath;

    @ValueMapValue
    private String xfPath;

    @ValueMapValue
    private String variation;

    @Inject
    private ResourceResolver resolver;

    public String getRenderedData() {

        try {
            // ✅ CONTENT FRAGMENT RENDERING
            if ("cf".equals(fragmentType) && cfPath != null) {

                Resource res = resolver.getResource(cfPath);
                if (res == null) return "CF Resource Not Found";

                ContentFragment cf = res.adaptTo(ContentFragment.class);
                if (cf == null) return "Not a Content Fragment";

                ContentElement element = cf.getElement("title");
                if (element == null) return "Title element not found";

                if (variation != null && !variation.isEmpty()) {
                    return element.getVariation(variation).getContent();
                } else {
                    return element.getContent();
                }
            }

            // ✅ EXPERIENCE FRAGMENT RENDERING
            if ("xf".equals(fragmentType) && xfPath != null && variation != null) {
                return xfPath + "/jcr:content/root/" + variation;
            }

        } catch (Exception e) {
            return "Rendering Error: " + e.getMessage();
        }

        return "No Data Found";
    }
}
