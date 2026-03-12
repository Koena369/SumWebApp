/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package za.ac.tut.web;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import za.ac.tut.model.SumCalculator;

/**
 *
 * @author Student
 */
public class SumServlet extends HttpServlet {


 
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try{
            int num1 = Integer.parseInt(request.getParameter("num1"));
            int num2 = Integer.parseInt(request.getParameter("num2"));
            
            SumCalculator sc = new SumCalculator(num1 , num2);
            int sum = sc.calculateSum();
            
            request.setAttribute("sum",sum);
            RequestDispatcher disp = request.getRequestDispatcher("sum_result.jsp");
            disp.forward(request, response);
        }catch(NumberFormatException e){
            request.setAttribute("error","Please enter valid numbers only.");
            RequestDispatcher disp = request.getRequestDispatcher("sum_result.jsp");
            disp.forward(request, response);
        }
    }

  
}
