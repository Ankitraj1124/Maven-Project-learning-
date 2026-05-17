import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

@WebServlet("welcome")
public class WelcomeServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);// we pass false so that to indicate that we don't need to create new session as it already exist in server side
                                                      // we simply fetch data from there
        String name=(session!=null)? (String)session.getAttribute("Username") : "Guest"; // if session is no null hen we ake username from session as String otherwise we mark this req as guest
        String email=(session!=null)? (String)session.getAttribute("UserEmail") : "NotAvailable"; // if session is no null hen we ake username from session as String otherwise we mark this req as guest

        Cookie[] cookies = req.getCookies();// there can be more than one cookie
        if(cookies!=null){
            for (Cookie c : cookies) {
                if(c.getName().equalsIgnoreCase("user")){
                       URLDecoder.decode(c.getValue(), StandardCharsets.UTF_8.toString());// we stored the encoded values hence while fetching we need to decode it
                       resp.setContentType("text/html");
                       PrintWriter out = resp.getWriter();

                       out.println("<h2> Welcome buddy "+ name +"</h2>");
                       out.println("<h2> your Email :"+ email +"</h2>");
                }
            }
        }
    }
}
