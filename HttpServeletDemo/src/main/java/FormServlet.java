import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletRequestWrapper;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/login")
public class FormServlet extends HttpServlet{
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        res.setContentType("text/html");// this tell the bowser that the response is HTML content
                                        //browser reads it as web page otherwise it would have print raw HTML code
        PrintWriter out = res.getWriter();//this Printout object is used to send response to browser

        //Earlier we use to write frontend and backend at the same place
        //now we don't use this method as HTML and java logic use to get mixed and program gets confusing
        out.println("<h2> Welcome to CSF</h2>");
        out.println("<h3> you can contact us at 92233859969</h3>");
        out.println("<h4>..... get method is called......</h4>");

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String name=req.getParameter("name");
        String course=req.getParameter("course");

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        out.println("<h2>Student Details </h2>");
        out.println("<p>Student name: "+ name+ " <p>");
        out.println("<p>Student name: "+ course+ " <p>");
        out.println("<h4>...... post method is called.....<h4>");

    }
}
