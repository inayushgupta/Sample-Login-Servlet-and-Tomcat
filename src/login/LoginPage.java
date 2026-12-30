package login;

import java.io.*;
import java.util.HashMap;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;



public class LoginPage extends HttpServlet {

    final private HashMap<String, String> userAndPassword = new HashMap<>();

    @Override
    public void init() {
        userAndPassword.put("ayush", "123");
        userAndPassword.put("anushka", "456");
    }


    private String fileToString(String filename) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(filename));

        return reader.readAllAsString();
    }

    private void forwarder(HttpServletRequest req, HttpServletResponse resp, String filename)
    throws IOException, ServletException {
        RequestDispatcher rd = req.getRequestDispatcher(filename);
        rd.forward(req, resp);
    }

    public void doGet(HttpServletRequest req, HttpServletResponse resp)
        throws ServletException, IOException {

        forwarder(req, resp, "loginpage.html");
    }

    public void doPost(HttpServletRequest req, HttpServletResponse resp)
    throws ServletException, IOException{

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        if (userAndPassword.containsKey(username) && (userAndPassword.get(username).equals(password))) {
            forwarder(req, resp, "welcome.html");
        } else {
            forwarder(req, resp, "loginpagered.html");
        }

    }




}
