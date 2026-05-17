import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
//This is an annotation used in Jakarta Servlet to map a URL to a servlet.
// removes the tension of writing Jakarta deployment syntax in WEB-INF file
@WebServlet("/login")  //“When the user visits /login, run this servlet.”
public class LoginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String Name = req.getParameter("name");
        String Email = req.getParameter("email");

        HttpSession session = req.getSession();// taking HttpSession object from Http request
        session.setAttribute("Username", Name);
        session.setAttribute("UserEmail", Email);
        //This line is used to encode a string (usually for use in a URL) so that it becomes safe to send over HTTP.
         String encodeName= URLEncoder.encode(Name, StandardCharsets.UTF_8.toString());//URLEncoder.encode(...)
                                                    //This method converts a normal string into a URL-safe format.
                                                   //It replaces special characters with encoded values.
                                                   //"Ankit Raj" → "Ankit+Raj"
                                                  //"hello@123" → "hello%40123"
        Cookie cookie = new Cookie("user", encodeName);
        cookie.setMaxAge(60*60);// this cookies will stay 3600sec=1hour after that it will be deleted
                                // hence no session id will be sent via this cookie and we need to create a new session again
        resp.addCookie(cookie);//It sends the cookie from the server to the user's browser via which session id is sent


        //redirect to WelcomeServlet
        resp.sendRedirect("welcome");


    }
}
