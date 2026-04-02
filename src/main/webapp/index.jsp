<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Product Discount Calculator</title>
</head>
<body>
<h2>Product Discount Calculator</h2>
<form action="calculateDiscount" method="post">
    <label>Product Description: </label><br/>
    <input type ="text" name="description" placeholder="Ex: Laptop dell"/><br/>
    <label>Product Price: </label><br/>
    <input type ="text" name="price" placeholder="Ex: 100000"/><br/>
    <label>Discount Precent: </label><br/>
    <input type ="text" name="discount" placeholder="Ex: 10"/><br/>
    <input type="submit" value="Calculate Discount"/>
</form>
<br/>
</body>
</html>