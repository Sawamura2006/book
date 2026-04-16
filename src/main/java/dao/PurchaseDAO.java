package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import bean.Item;
import bean.Product;

public class PurchaseDAO extends DAO {
	public boolean insert(List<Item> cart, String name, String address) throws Exception {
		Connection con=getConnection();
		con.setAutoCommit(false);

		for (Item item : cart) {
			PreparedStatement st=con.prepareStatement(
				"insert into purchase(product_id, product_name, "+
				"product_price, product_count, customer_name, "+
				"customer_address) values(?, ?, ?, ?, ?, ?)");
			Product p=item.getProduct();
			st.setInt(1, p.getId());
			st.setString(2, p.getName());
			st.setInt(3, p.getPrice());
			st.setInt(4, item.getCount());
			st.setString(5, name);
			st.setString(6, address);
			int line=st.executeUpdate();
			st.close();

			if (line!=1) {
				con.rollback();
				con.setAutoCommit(true);
				con.close();
				return false;
			}
		}

		con.commit();
		con.setAutoCommit(true);
		con.close();
		return true;
	}
	
	public List<Item> selectPurchase (String name, String address) throws Exception {
		List<Item> list=new ArrayList<>();
		
		Connection con=getConnection();
		PreparedStatement st=con.prepareStatement(
				"select * from PURCHASE "
				+ "where CUSTOMER_NAME = ? and CUSTOMER_ADDRESS = ?");
		st.setString(1,name);
		st.setString(2, address);
		ResultSet rs=st.executeQuery();
		
		while (rs.next()) {
			Item item=new Item();
			Product p=item.getProduct();
			p.setId(rs.getInt("PRODUCT_ID"));
			p.setName(rs.getString("PRODUCT_NAME"));
			p.setPrice(rs.getInt("PRODUCT_PRICE"));
			item.setCount(rs.getInt("PRODUCT_COUNT"));
			list.add(item);
		}
		
		con.commit();
		con.close();
		return list;
	}
}
