package com.fundacion.controller;

import com.fundacion.dao.AnimalDAO;
import com.fundacion.model.Animal;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/ListarAnimalesServlet")
public class ListarAnimalesServlet extends HttpServlet {
    private final AnimalDAO dao = new AnimalDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        List<Animal> lista = dao.obtenerAnimales();
        request.setAttribute("animales", lista);
        request.getRequestDispatcher("listar.jsp").forward(request, response);
    }
}
