import java.io.*;
import jakarta.servlet.*; // Use javax.servlet for Tomcat 9 and earlier
import jakarta.servlet.http.*;

public class My extends HttpServlet {
	static int serialNumber=0;
	
	static int getLastSerialNumber(String fullPath)
	{
		String lastLine = "", secondLastLine="";
        String currentLine;
        try (BufferedReader br = new BufferedReader(new FileReader(fullPath))) {
            while ((currentLine = br.readLine()) != null) {
                secondLastLine = lastLine;
				lastLine = currentLine;
            }
        }
		catch (IOException e) {
    e.printStackTrace();
}		if(lastLine.equals(""))
		return 0;
		else
		return Integer.parseInt(lastLine);
	}
	static boolean isHoliday(String d)
	{
		// to be implemented
		return true;
	}
	
	static boolean isForceClose()
	{
		// to be implemented
		return true;
	}
	static boolean isBreakOrNonWorkingTime(int rTimeMin)
	{
	if(rTimeMin < 600 || rTimeMin > 1320 || (rTimeMin>825 && rTimeMin<900)  || (rTimeMin>1065 && rTimeMin<1110))
			return true;
		else
			return false;
		
	}
	static boolean isTimeOverlap(int rTimeMin, int eTimeMin)
	{
		if(Math.abs(rTimeMin-eTimeMin) < 15)
			return true;
		else
			return false;
	}
	
	static boolean isDupOrOverlap(String reqData, String fullPath)
	{
		String fields[] = reqData.split("\n");
				
		try (BufferedReader br = new BufferedReader(new FileReader(fullPath))) {
    String line, line2, line3, line4, line5;
	
    while ((line = br.readLine()) != null) {
        
		if(line.equals("\n"))
		return false;
		
		line2 = br.readLine();
		line3 = br.readLine();
		line4 = br.readLine();
		line5 = br.readLine();
		System.out.println(line4 + " and " + fields[3].substring(0,2));
		
		int rTimeMin = Integer.parseInt(fields[3].substring(3));
		int eTimeMin =  Integer.parseInt(line4.substring(3));
		int rTimeHr = Integer.parseInt(fields[3].substring(0,2));
		int eTimeHr =  Integer.parseInt(line4.substring(0,2)); 
		
		
		
		
		if((line3.equalsIgnoreCase(fields[2]) && isTimeOverlap(rTimeHr*60+rTimeMin, eTimeHr*60+eTimeMin)) || isBreakOrNonWorkingTime(rTimeHr*60+rTimeMin))
		{serialNumber--;return true;}
	
		}
} catch (Exception e) {
    e.printStackTrace();
}	
	return false;	
	}
	
	
   static boolean appendAppointment(String data, String fullPath)
	{
		
		
		if(!isDupOrOverlap(data, fullPath))
		{
		String fields[] = data.split("\n");
		int rTimeMin = Integer.parseInt(fields[3].substring(3));
		int rTimeHr = Integer.parseInt(fields[3].substring(0,2));
		if(isBreakOrNonWorkingTime(rTimeHr*60+rTimeMin))
		return false;
		
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(fullPath, true))) {
    bw.write(data);
    bw.newLine(); // Adds a platform-dependent newline
	System.out.println("Appointment data saved.");
	//System.out.println(System.getProperty("user.dir"));
} catch (IOException e) {
    e.printStackTrace();
}
		return true;
		}
		
return false;
	}


	
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
				System.out.println(request.getPathInfo());
		response.setContentType("text/html");
		response.addHeader("Access-Control-Allow-Origin", "*");
        PrintWriter out = response.getWriter();
        out.println("doGet called.");

	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
				
				String filePath = getServletContext().getRealPath("/MasterAppointmentList.txt");
				System.out.println(filePath);
				StringBuilder sb = new StringBuilder();

    String line;
    try (BufferedReader reader = request.getReader()) {
        while ((line = reader.readLine()) != null) {
            sb.append(line+"\n");
        }
    }
		String requestBody = sb.toString();
		serialNumber = getLastSerialNumber(filePath);	
		response.setContentType("text/html");
		response.setHeader("Access-Control-Allow-Origin", "*");
		PrintWriter out = response.getWriter();
		if(appendAppointment(requestBody+(++serialNumber), filePath))
		{
		out.println(requestBody+(serialNumber));
		}
		else
		{
		out.println("Record already exists.");
		response.setStatus(HttpServletResponse.SC_CONFLICT);
		}
			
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

/*
Appointment Request Body Content Sequentially In A String Format

Patient_Name
Patient_Contact
Appointment Date DD/MM/YYYY
Appointment Time HH:MM (24HRS)

Onkar Kulkarni
8766516539
20.04.2026
19:00

*/