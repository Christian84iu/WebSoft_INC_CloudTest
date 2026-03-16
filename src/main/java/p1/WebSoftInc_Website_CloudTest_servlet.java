package p1;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.BufferedReader;
import java.io.IOException;

import com.google.gson.Gson;
import com.google.gson.JsonObject;

/**
 * Servlet implementation class WebSoftInc_Website_CloudTest_servlet
 */
@WebServlet("/WebSoftInc_Website_CloudTest_servlet")
public class WebSoftInc_Website_CloudTest_servlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	 int nummer = 0;
	
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    	// TODO: Nummer aus Datenbank auslesen
    	nummer = nummer +1;

        Gson gson = new Gson();
       
        JsonObject jsonOutput = new JsonObject();
        jsonOutput.addProperty("nummer", nummer);
  
        response.setContentType("application/json");
        response.getWriter().write(gson.toJson(jsonOutput));
    }
}
