package tool;

import java.io.PrintWriter;

//共通している箇所は1箇所にまとめて記載する
//修正も簡単
public class Page {  
	public static void header(PrintWriter out) { 
		out.println("<!DOCTYPE html>"); 
		out.println("<html>");
		out.println("<head>"); 
		out.println("<meta charset='UTF-8'>"); 
		out.println("<title>Servlet/JSP Sample Programs</title>"); 
		out.println("</head>"); 
		out.println("<body>"); 
	} 
	public static void footer(PrintWriter out) { 
		out.println("</body>"); 
		out.println("</html>"); 
	} 
}