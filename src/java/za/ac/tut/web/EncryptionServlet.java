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
import za.ac.tut.model.EncryptionClass;

/**
 *
 * @author skosa
 */
public class EncryptionServlet extends HttpServlet {

   
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
       
        String plainMesg=request.getParameter("plainText");
        request.setAttribute("plainMesg",plainMesg);
        EncryptionClass en=new EncryptionClass(plainMesg);
        String encrypted=en.encryptedMessage(plainMesg);
        request.setAttribute("encrypted", encrypted);
        
        
        RequestDispatcher disp=request.getRequestDispatcher("view.jsp");
       disp.forward(request, response);
    
    }
    }

    