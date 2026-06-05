import java.io.*;
import jakarta.servlet.*; // Use javax.servlet for Tomcat 9 and earlier
import jakarta.servlet.http.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class FullList extends HttpServlet {
	
	static String pathInfo;
  	
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
			
			
			String filePath = getServletContext().getRealPath("/MasterAppointmentList.txt");
				System.out.println(filePath);

//File myFile = new File(filePath);
			
			
			pathInfo=request.getRequestURI();
			//	System.out.println(pathInfo);
				String today=new SimpleDateFormat("dd-MM-yyyy").format(new Date());
				pathInfo = pathInfo.substring(13);
			//	System.out.println(pathInfo);
		response.setContentType("text/html");
		response.addHeader("Access-Control-Allow-Origin", "*");
        PrintWriter out = response.getWriter();
		
		
if(pathInfo.equalsIgnoreCase("FullList"))
{
		
	try (BufferedReader br = new BufferedReader(new FileReader(getServletContext().getRealPath("/MasterAppointmentList.txt")))) {
    String line, line2, line3, line4, line5;
	out.println("<html><title>Appointment List</title><body>");
    out.println("<h2>Appointment List</h2>");
    out.println("<table border='1' cellpadding='10'>");
    // 3. Define the Table Header
    out.println("<tr><th>Patient Name</th><th>Contact</th><th>Appointment Date</th><th>Time</th><th>Serial Number</th></tr>");
    while ((line = br.readLine()) != null) {
		if(line.equals("\n"))
			break;
		line2 = br.readLine();
		line3 = br.readLine();
		line4 = br.readLine();
		line5 = br.readLine();
		out.println("<tr><td>"+line+"</td><td>"+line2+"</td><td>"+line3+"</td><td>"+line4+"</td><td>"+line5+"</td></tr>");
			
    }
	} catch (IOException e) {
    e.printStackTrace();
	}
    // 5. Close the table and HTML tags
    out.println("</table>");
    out.println("</body></html>");
}


}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
							
				StringBuilder sb = new StringBuilder();

				String line, today;
    try (BufferedReader reader = request.getReader()) {
        while ((line = reader.readLine()) != null) {
            sb.append(line+"\n");
        }
    }
	catch (IOException e) {
    e.printStackTrace();
	}
	
		String requestBody = sb.toString();
		System.out.print(requestBody);
		today = requestBody.trim();
		System.out.print(today);
		
		response.setContentType("text/html");
		response.setHeader("Access-Control-Allow-Origin", "*");
		PrintWriter out = response.getWriter();
		
				
		try (BufferedReader br = new BufferedReader(new FileReader(getServletContext().getRealPath("/MasterAppointmentList.txt")))) {
    String line1, line2, line3, line4, line5;
	out.println("<html><title>Appointment List</title><body>");
    out.println("<h2>Appointment List</h2>");
    out.println("<table border='1' cellpadding='10'>");
    // 3. Define the Table Header
    out.println("<tr><th>Patient Name</th><th>Contact</th><th>Appointment Date</th><th>Time</th><th>Serial Number</th></tr>");
    while ((line1 = br.readLine()) != null) {
		if(line1.equals("\n"))
			break;
		line2 = br.readLine();
		line3 = br.readLine();
		line4 = br.readLine();
		line5 = br.readLine();
		if(line3.equals(today))
		out.println("<tr><td>"+line1+"</td><td>"+line2+"</td><td>"+line3+"</td><td>"+line4+"</td><td>"+line5+"</td></tr>");
		}
		
	} catch (IOException e) {
    e.printStackTrace();
	}
    // 5. Close the table and HTML tags
    out.println("</table>");
    out.println("</body></html>");
		
				
	}
	protected void doOptions(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        // Set CORS headers to allow browser preflight requests
        resp.setHeader("Access-Control-Allow-Origin", "*");
        resp.setHeader("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
        resp.setHeader("Access-Control-Allow-Headers", "Access-Control-Allow-Origin, Content-Type, Authorization");
        
        // Max Age tells the browser to cache this OPTIONS response for 24 hours
        resp.setHeader("Access-Control-Max-Age", "86400");
        
        // Standard "Allow" header listing supported methods
        resp.setHeader("Allow", "GET, POST, OPTIONS");
        
        // Ensure the response status is 200 (OK) or 204 (No Content)
        resp.setStatus(HttpServletResponse.SC_OK);
    }
}