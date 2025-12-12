//package com.example.aem.servlets;
//
//import com.day.cq.search.Query;
//import com.day.cq.search.QueryBuilder;
//import com.day.cq.search.result.SearchResult;
//import org.apache.sling.api.SlingHttpServletRequest;
//import org.apache.sling.api.SlingHttpServletResponse;
//import org.apache.sling.api.servlets.SlingAllMethodsServlet;
//import org.json.JSONArray;
//import org.json.JSONObject;
//import org.osgi.service.component.annotations.Component;
//
//import javax.servlet.Servlet;
//import java.io.IOException;
//
//@Component(
//    service = Servlet.class,
//    property = {
//        "sling.servlet.paths=/bin/pageList"
//    }
//)
//public class PageListServlet extends SlingAllMethodsServlet {
//    @Override
//    protected void doGet(SlingHttpServletRequest request, SlingHttpServletResponse response) throws IOException {
//        QueryBuilder queryBuilder = request.getResourceResolver().adaptTo(QueryBuilder.class);
//
//        // Build QueryBuilder predicate map using a provided query
//        Map<String, String> predicate = new HashMap<>();
//        predicate.put("path", "/content/umbraco");
//        predicate.put("type", "nt:unstructured");
//        predicate.put("property", "rawHtml");
//        predicate.put("property.operation", "like");
//        predicate.put("property.value", "/media/%");
//        predicate.put("p.limit", "-1");
//
//        Query query = queryBuilder.createQuery(PredicateGroup.create(predicate), request.getSession());
//        SearchResult result = query.getResult();
//
//        JSONArray pages = new JSONArray();
//        result.getHits().forEach(hit -> {
//            try {
//                pages.put(hit.getPath());
//            } catch (Exception e) {
//                // Handle error
//            }
//        });
//
//        response.setContentType("application/json");
//        response.getWriter().write(new JSONObject().put("pages", pages).toString());
//    }
//}
