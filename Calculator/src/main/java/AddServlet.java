import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;
import java.io.IOException;


public class AddServlet extends HttpServlet {
		public void doGet(HttpServletRequest req , HttpServletResponse res)throws IOException{
				int i = Integer.parseInt(req.getParameter("num1"));
				int j = Integer.parseInt(req.getParameter("num2"));
				
				int result = i+j;
				
				PrintWriter out = res.getWriter();
				out.println("Result :- "+result);
		}
		public void doPost(HttpServletRequest req , HttpServletResponse res)throws IOException{
			int i = Integer.parseInt(req.getParameter("num1"));
			int j = Integer.parseInt(req.getParameter("num2"));
			
			int result = i+j;
			
			PrintWriter out = res.getWriter();
			out.println("<html><head><style>div{background-color:yellow}</style></head><body>");
			out.println("<div> Result :- "+result+"</div>");
			out.println("</body></html>");
	}
}	
