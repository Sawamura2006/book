package chapter25;

import java.util.ArrayList;
import java.util.List;

import bean.Item;
import bean.Product;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class CartAddAction extends Action {

	@SuppressWarnings("unchecked")
	public String execute(
		HttpServletRequest request, HttpServletResponse response
	) throws Exception {

		HttpSession session=request.getSession();

		int id=Integer.parseInt(request.getParameter("id"));
		
		// sessionにすでに入っている値を取得
		List<Item> cart=(List<Item>)session.getAttribute("cart");
		// 空だったら新規のカートを作成
		if (cart==null) {
			cart=new ArrayList<Item>();
			//カートのリストをsessionに保存
			session.setAttribute("cart", cart);
		}

		// カートに追加する値がすでにあったら＋1して
		// cart.jspに移動する
		for (Item i : cart) {
			if (i.getProduct().getId()==id) {
				i.setCount(i.getCount()+1);
				return "cart.jsp";
			}
		}

		// カートに追加する商品がなかったら新しく追加する
		List<Product> list=(List<Product>)session.getAttribute("list");
		for (Product p : list) {
			if (p.getId()==id) {
				Item i=new Item();
				i.setProduct(p);
				i.setCount(1);
				cart.add(i);
			}
		}
		return "cart.jsp";
	}
}
