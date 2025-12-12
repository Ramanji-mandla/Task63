package com.task63.core.filters;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.resource.LoginException;
import org.apache.sling.api.resource.ResourceResolver;
import org.apache.sling.api.resource.ResourceResolverFactory;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

import javax.jcr.Node;
import javax.jcr.RepositoryException;
import javax.jcr.Session;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import java.io.IOException;
import java.util.*;

@Component(
        service = Filter.class,
        property = {
                "sling.filter.scope=REQUEST",
                "service.ranking=1000"
        }
)
public class UserPasswordHistoryFilter implements Filter {

    @Reference
    private ResourceResolverFactory resolverFactory;

    // private static final String SUBSERVICE = "datawrite";

    @Override
    public void init(FilterConfig filterConfig) {}

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        SlingHttpServletRequest slingRequest = (SlingHttpServletRequest) request;
        SlingHttpServletResponse slingResponse = (SlingHttpServletResponse) response;

        String path = slingRequest.getRequestPathInfo().getResourcePath();

        if (path != null && path.startsWith("/home/users/") &&
                "POST".equalsIgnoreCase(slingRequest.getMethod())) {

            String newPassword = slingRequest.getParameter("rep:password");
            if (newPassword != null && !newPassword.isEmpty()) {
                try (ResourceResolver resolver =slingRequest.getResourceResolver()) {
                    Session session = resolver.adaptTo(Session.class);
                
                    if (session != null && session.nodeExists(path)) {
                        Node userNode = session.getNode(path);

                        // Password history node
                        Node historyNode;
                        if (!userNode.hasNode("passwordHistory")) {
                            historyNode = userNode.addNode("passwordHistory");
                        } else {
                            historyNode = userNode.getNode("passwordHistory");
                        }

                        // Collect last 3 passwords
                        List<String> lastPasswords = new ArrayList<>();
                        if (historyNode.hasNodes()) {
                            Iterator<Node> children = historyNode.getNodes();
                            while (children.hasNext()) {
                                Node child = children.next();
                                if (child.hasProperty("value")) {
                                    lastPasswords.add(child.getProperty("value").getString());
                                }
                            }
                        }

                        // Check if new password matches last 3
                        if (lastPasswords.contains(newPassword)) {
                            slingResponse.getWriter().write("Error: New password cannot be the same as last 3 passwords.");
                            return;
                        }

                        // Add new password as latest
                        Node newPwdNode = historyNode.addNode("pwd_" + System.currentTimeMillis());
                        newPwdNode.setProperty("value", newPassword);

                        // Keep only last 3
                        List<Node> historyList = new ArrayList<>();
                        Iterator<Node> allNodes = historyNode.getNodes();
                        while (allNodes.hasNext()) {
                            historyList.add(allNodes.next());
                        }
                        // Sort by name (timestamp order)
                        // Sort by node name (timestamp order)
                        historyList.sort((n1, n2) -> {
                            try {
                                return n1.getName().compareTo(n2.getName());
                            } catch (RepositoryException e) {
                                throw new RuntimeException(e);
                            }
                        });


                        while (historyList.size() > 3) {
                            Node oldest = historyList.remove(0);
                            oldest.remove();
                        }

                        session.save();
                    }
                } catch (RepositoryException e) {
                    throw new ServletException("Password history check failed", e);
                }
            }
        }

        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {}

    // private ResourceResolver getServiceResolver() throws LoginException {
    //     Map<String, Object> auth = new HashMap<>();
    //     auth.put(ResourceResolverFactory.SUBSERVICE, SUBSERVICE);
    //     return resolverFactory.getServiceResourceResolver(auth);
    // }
}
