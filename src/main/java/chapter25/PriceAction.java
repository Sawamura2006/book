package chapter25;

import java.util.List;

import bean.Product;
import dao.ProductDAO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class PriceAction extends Action {
	public String execute(
		HttpServletRequest request, HttpServletResponse response
	) throws Exception {

		HttpSession session=request.getSession();

		// キーワードを取得
		if (request.getParameter("start").isEmpty() || request.getParameter("end").isEmpty()) {
			return "product.jsp";
		}
		int start=Integer.parseInt(request.getParameter("start"));
		int end=Integer.parseInt(request.getParameter("end"));
		
		
		ProductDAO dao=new ProductDAO();
		List<Product> list=dao.search(start,end);

		// sessionに検索結果をいれる
		session.setAttribute("list", list);

		return "product.jsp";
	}
}
