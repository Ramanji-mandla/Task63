// package com.task63.core.servlets;

// import com.day.cq.search.Query;
// import com.day.cq.search.QueryBuilder;
// import com.day.cq.search.result.Hit;
// import com.day.cq.search.result.SearchResult;
// import com.google.gson.JsonArray;
// import com.google.gson.JsonObject;
// import org.apache.sling.api.SlingHttpServletRequest;
// import org.apache.sling.api.SlingHttpServletResponse;
// import org.apache.sling.api.servlets.SlingSafeMethodsServlet;
// import org.osgi.service.component.annotations.Component;
// import org.osgi.service.component.annotations.Reference;

// import javax.jcr.Session;
// import javax.servlet.Servlet;
// import javax.servlet.ServletException;
// import java.io.IOException;
// import java.util.HashMap;
// import java.util.Map;

// @Component(
//         service = Servlet.class,
//         property = {
//                 "sling.servlet.paths=/bin/customsearch",
//                 "sling.servlet.methods=GET"
//         }
// )
// public class CustomSearchServlet extends SlingSafeMethodsServlet {

//     @Reference
//     private QueryBuilder queryBuilder;

//     @Override
//     protected void doGet(SlingHttpServletRequest request, SlingHttpServletResponse response)
//             throws ServletException, IOException {

//         String term = request.getParameter("fulltext");
//         String rootPath = request.getParameter("path");
//         if (rootPath == null || rootPath.isEmpty()) {
//             rootPath = "/content";
//         }

//         Map<String, String> predicate = new HashMap<>();
//         predicate.put("path", rootPath);
//         predicate.put("fulltext", term);
//         predicate.put("group.p.or", "true");
//         predicate.put("group.1_type", "cq:Page");
//         predicate.put("group.2_type", "dam:Asset");
//         predicate.put("orderby", "@jcr:score");
//         predicate.put("p.limit", "20");

//         Session session = request.getResourceResolver().adaptTo(Session.class);
//         Query query = queryBuilder.createQuery(com.day.cq.search.eval.PredicateGroup.create(predicate), session);
//         SearchResult result = query.getResult();

//         JsonArray jsonResults = new JsonArray();
//         for (Hit hit : result.getHits()) {
//             try {
//                 JsonObject obj = new JsonObject();
//                 obj.addProperty("title", hit.getTitle());
//                 obj.addProperty("url", hit.getPath());
//                 jsonResults.add(obj);
//             } catch (Exception e) {
//                 // skip invalid hit
//             }
//         }

//         response.setContentType("application/json");
//         response.getWriter().write(jsonResults.toString());
//     }
// }

