package servletreadallparameters;

import java.io.IOException;
import java.io.PrintWriter;

import java.util.Enumeration;

import javax.servlet.ServletException;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ServletReadAllParameters extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        String title = "Write All Parameters";
        
        try 
        {
            out.println("<!DOCTYPE html>" + 
                    "<html>\n" +
                    "<head><title>" + title + "</title></head>\n" +
                    "<body bgcolor = \"#f0f0f0\">\n" +
                    "<h1 align = \"center\">" + title + "</h1>\n" +
                    "<table width = \"100%\" border = \"1\" align = \"center\">\n" +
                    "<tr bgcolor = \"#949494\">\n" +
                        "<th>Param Name</th>" +
                        "<th>Param Value(s)</th>\n"+
                    "</tr>\n"
            );
            
            Enumeration parameters = request.getParameterNames();
        
            while(parameters.hasMoreElements())
            {
                String parameterName = (String)parameters.nextElement();
                out.print("<tr><td>" + parameterName + "</td>\n<td>");
                String[] paramValues = request.getParameterValues(parameterName);

                // Read single valued data
                if (paramValues.length == 1) {
                    String paramValue = paramValues[0];
                    if (paramValue.length() == 0)
                        out.println("<i>No Value</i>");
                    else
                        out.println(paramValue);
                } 
                else {
                // Read multiple valued data
                    out.println("<ul>");

                    for(int i = 0; i < paramValues.length; i++) {
                        out.println("<li>" + paramValues[i]);
                    }
                    out.println("</ul>");
                }      
            }
            out.println("</tr>\n</table>\n</body></html>");
        } 
        finally
        {
            out.close();
        }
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
