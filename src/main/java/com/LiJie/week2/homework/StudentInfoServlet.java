package com.LiJie.week2.homework;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

public class StudentInfoServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        // 解决中文乱码
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        // 替换成你的真实信息
        String name = "LiJie";
        String studentId = "2024061010000319";
        Date now = new Date();

        // 输出页面内容
        out.println("<html>");
        out.println("<head><title>Student Info</title></head>");
        out.println("<body>");
        out.println("<p>Name : " + name + "</p >");
        out.println("<p>ID : " + studentId + "</p >");
        out.println("<p>Date and Time " + now + "</p >");
        out.println("</body>");
        out.println("</html>");
    }
}