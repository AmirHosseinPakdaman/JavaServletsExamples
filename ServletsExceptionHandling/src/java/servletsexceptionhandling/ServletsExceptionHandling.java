package servletsexceptionhandling;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ServletsExceptionHandling extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        Throwable throwable = (Throwable)request.getAttribute("javax.servlet.error.exception");
        
        Integer statusCode = (Integer)request.getAttribute("javax.servlet.error.status_code");
        
        String servletName = (String) request.getAttribute("javax.servlet.error.servlet_name");
        
        if (servletName == null) {
            servletName = "Unknown";
        }
        
        String requestURI = (String)request.getAttribute("javax.servlet.error.request_uri");
        
        if (requestURI == null) {
         requestURI = "Unknown";
        }
        
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        String title = "Error/Exception Information";
        String docType =
         "<!doctype html public \"-//w3c//dtd html 4.0 " +
         "transitional//en\">\n";
         
        out.println(docType +
         "<html>\n" +
         "<head><title>" + title + "</title></head>\n" +
         "<body bgcolor = \"#f0f0f0\">\n");
        
        if(throwable == null && statusCode == null)
        {
            out.println("<h2>Error information is missing</h2>");
            out.println("Please Return To The <a href = \"" + response.encodeURL("http://localhost:8080/") + "\">Home Page</a>.");
        }
        
        else if(statusCode != null)
        {
            out.println("The status code : " + statusCode);
        }
        
        else
        {
            out.println("<h2>Error information</h2>");
            out.println("Servlet Name : " + servletName + "</br></br>");
            out.println("Exception Type : " + throwable.getClass().getName() + "</br></br>");
            out.println("The request URI: " + requestURI + "<br><br>");
            out.println("the Exception Message ; " + throwable.getMessage());
        }
        out.println("</body>");
        out.println("</html>");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }

}
