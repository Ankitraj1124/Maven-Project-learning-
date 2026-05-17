import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

public class MyFirstWebApp extends GenericServlet {

    @Override
    public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
      res.setContentType("text/html");         //response is sent in text form or HTML
      PrintWriter out = res.getWriter();       //getWriter() is a method which return a PrintWriter object using which we print anything
      out.println("<h1>Hello from MyFirstWebApp</h1>");

    }
}
