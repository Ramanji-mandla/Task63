package com.task63.core.servlets;

import com.adobe.cq.dam.cfm.ContentFragment;
import com.google.gson.Gson;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.api.resource.ResourceResolver;
import org.apache.sling.api.servlets.SlingSafeMethodsServlet;
import org.osgi.service.component.annotations.Component;

import javax.servlet.Servlet;
import javax.servlet.ServletException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Component(
        service = Servlet.class,
        property = {
                "sling.servlet.paths=/bin/fragment/variations",
                "sling.servlet.methods=GET"
        }
)
public class FragmentVariationServlet extends SlingSafeMethodsServlet {

    @Override
    protected void doGet(SlingHttpServletRequest request,
                         SlingHttpServletResponse response)
            throws ServletException, IOException {

        String path = request.getParameter("path");

        List<String> variations = new ArrayList<>();

        if (path != null && !path.isEmpty()) {

            ResourceResolver resolver = request.getResourceResolver();
            Resource res = resolver.getResource(path);

            if (res != null && path.contains("/dam/")) {
                // ✅ CONTENT FRAGMENT
                ContentFragment cf = res.adaptTo(ContentFragment.class);

                if (cf != null) {
                    cf.listAllVariations().forEachRemaining(v ->
                            variations.add(v.getName())
                    );
                }

            } else if (res != null) {
                // ✅ EXPERIENCE FRAGMENT
                res.getChildren().forEach(child ->
                        variations.add(child.getName())
                );
            }
        }

        response.setContentType("application/json");
        response.getWriter().write(new Gson().toJson(variations));
    }
}
