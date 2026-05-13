<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList" %>
<%@ page import="com.boot.dto.ItemDTO" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>상품 목록</title>
</head>
<body>
    <h2>결과 보기</h2>
    <table border="1" style="width:400px; text-align:center; border-collapse:collapse;">
        <tr>
            <th>상품명</th>
            <th>가격</th>
            <th>설명</th>
        </tr>
        <%
            ArrayList<ItemDTO> list = (ArrayList<ItemDTO>)request.getAttribute("itemList");
            if (list != null) {
                for (ItemDTO dto : list) {
        %>
                <tr>
                    <td><%= dto.getName() %></td>
                    <td><%= dto.getPrice() %></td>
                    <td><%= dto.getDescription() %></td>
                </tr>
        <%
                }
            }
        %>
    </table>
    <br>
</body>
</html>