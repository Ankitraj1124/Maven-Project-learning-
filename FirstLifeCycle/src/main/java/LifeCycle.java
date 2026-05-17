import jakarta.servlet.*;

import java.io.IOException;
import java.io.PrintWriter;

public class LifeCycle extends GenericServlet {

    // init  is used to initialize Servlet. It is called only once when 1st request hit the server.
    @Override
    public void init(ServletConfig config) throws ServletException {
        System.out.println("init called......servlet initialized");
    }
    @Override
    public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
        System.out.println("service called......Handling Request");
        res.setContentType("text/html");         //response is sent in text form or HTML
        PrintWriter out = res.getWriter();       //getWriter() is a method which return a PrintWriter object using which we print anything
        out.println("<h1>Hello from MyFirstWebApp</h1>");
    }@Override
    public void destroy(){
        System.out.println("destroy called......servlet destroyed");
    }
}
