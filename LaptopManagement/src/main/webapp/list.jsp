<%--
  Created by IntelliJ IDEA.
  User: User
  Date: 4/20/2026
  Time: 3:48 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html; charset = UTF-8"%>
<html>
<body>

<h2>Laptop List</h2>

<a href="laptops?action=add">Add</a>

<table border="1">
    <tr>
        <th>ID</th>
        <th>Model</th>
        <th>Brand</th>
        <th>Brand</th>
        <th>Price</th>
        <th>Quantity</th>
        <th>Image</th>
        <th>Action</th>
    </tr>

    <%
        java.util.List<com.laptop.laptopmanagement.model.Laptop> list = (java.util.List<com.laptop.laptopmanagement.model.Laptop>) request.getAttribute("list");

        for (com.laptop.laptopmanagement.model.Laptop l : list){
    %>
    <tr>
        <td><%= l.getId()%></td>
        <td><%= l.getModelName()%></td>
        <td><%= l.getBand()%></td>
        <td><%= l.getPrice()%></td>
        <td><%= l.getQuantity()%></td>
    </tr>

</table>

</body>
</html>
