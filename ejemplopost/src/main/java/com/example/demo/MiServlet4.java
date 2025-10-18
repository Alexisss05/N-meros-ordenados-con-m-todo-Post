package com.example.demo;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet(name = "miServlet", urlPatterns = "/holacuatro")
public class MiServlet4 extends HttpServlet {

	public MiServlet4() {
		
	}
	protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

	    String num1=req.getParameter("num1");
	    String num2=req.getParameter("num2");
	    String num3=req.getParameter("num3");
	    String num4=req.getParameter("num4");
	    String num5=req.getParameter("num5");

	    int n1 = Integer.parseInt(num1);
	    int n2 = Integer.parseInt(num2);
	    int n3 = Integer.parseInt(num3);
	    int n4 = Integer.parseInt(num4);
	    int n5 = Integer.parseInt(num5);

	    int[] numeros = {n1, n2, n3, n4, n5};
	    Arrays.sort(numeros);
	    
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        out.println("<html><body>");
        out.println("<h1>NÚMEROS ORDENADOS:</h1>");
        out.println("<ul>");
        for (int num : numeros) {
            out.println("<li>" + num + "</li>");
        }
        out.println("</ul>");
        out.println("</body></html>");
	}
}