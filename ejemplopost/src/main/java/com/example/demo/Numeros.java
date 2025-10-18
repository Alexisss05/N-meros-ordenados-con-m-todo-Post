package com.example.demo;

import java.io.IOException;
import java.util.Arrays;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class Numeros {

public static int[] numerosOrdenados;
public Numeros() {
		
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
	    int[] numerosOrdenados = numeros;
    }
		
}
