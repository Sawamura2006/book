<%@page contentType="text/html; charset=UTF-8" %>
<%@taglib prefix="c" uri="jakarta.tags.core" %>
<%@include file="../header.html" %>
<%@include file="menu.jsp" %>

<p>検索キーワードを入力してください。</p>
<form action="Product.action" method="post">
<input type="text" name="keyword">
<input type="submit" value="検索">
</form>

<p>検索したい値段の幅を入力して下さい</p>
<form action="Price.action" method="post">
<p><input type="text" name="start">～<input type="text" name="end"</p>
<input type="submit" value="検索">
</form>
<hr>

<form action="BulkProduct.action">
<table style="border-collapse:separate;border-spacing:10px;">
<c:forEach var="product" items="${list}">
	<tr>
	<td><input type="checkbox" name="check" value="${product.id}"</td>
	<td>商品${product.id}</td>
	<td><img src="image/${product.id}.jpg" height="64"></td>
	<td>${product.name}</td>
	<td>${product.price}円</td>
	<td><a href="CartAdd.action?id=${product.id}">カートに追加</a></td>
	</tr>
</c:forEach>
</table>
<input type="submit" value="一括追加">
</form>

<%@include file="../footer.html" %>
