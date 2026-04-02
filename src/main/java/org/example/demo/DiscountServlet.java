package org.example.demo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "discountServlet", value = "/calculateDiscount")
public class DiscountServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        request.setCharacterEncoding("utf-8");
        String description = request.getParameter("description");
     float price = Float.parseFloat(request.getParameter("price"));
     float discountPercent = Float.parseFloat(request.getParameter("discount"));
     float discountAmount = (float) (price * discountPercent * 0.01);
    float discountPrice = price- discountAmount;
    PrintWriter writer = response.getWriter();
        writer.println("<html>");
        writer.println("<head><title>Discount Result</title></head>");
        writer.println("<body>");
        writer.println("<h2>Kết quả tính chiết khấu:</h2>");
        writer.println("<p><b>Sản phẩm:</b> " + description + "</p>");
        writer.println("<p><b>Giá niêm yết:</b> " + price + "</p>");
        writer.println("<p><b>Tỷ lệ chiết khấu:</b> " + discountPercent + "%</p>");
        writer.println("<p><b>Lượng chiết khấu (Discount Amount):</b> " + discountAmount + "</p>");
        writer.println("<p><b>Giá sau chiết khấu (Discount Price):</b> " + discountPrice + "</p>");
        writer.println("</body>");
        writer.println("</html>");
    }
}
