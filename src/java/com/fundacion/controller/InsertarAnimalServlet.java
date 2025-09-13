package com.fundacion.controller;

import com.fundacion.dao.AnimalDAO;
import com.fundacion.model.Animal;
import java.io.IOException;
import java.sql.Date;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/InsertarAnimalServlet")
public class InsertarAnimalServlet extends HttpServlet {

    private final AnimalDAO animalDAO = new AnimalDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            String nombre = request.getParameter("nombre");
            String especie = request.getParameter("especie");
            String raza = request.getParameter("raza");
            int edad = Integer.parseInt(request.getParameter("edad"));
            String sexo = request.getParameter("sexo");
            String fechaIngresoStr = request.getParameter("fechaIngreso");
            String estado = request.getParameter("estado");

            // Validar fecha
            Date fechaIngreso = null;
            if (fechaIngresoStr != null && !fechaIngresoStr.trim().isEmpty()) {
                fechaIngreso = Date.valueOf(fechaIngresoStr);
            }

            Animal animal = new Animal(0, nombre, especie, raza, edad, sexo, fechaIngreso, estado);
            animalDAO.insertarAnimal(animal);

            request.setAttribute("mensaje", "✅ Animal registrado correctamente.");
            request.getRequestDispatcher("resultado.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace(); // muestra error real en consola
            request.setAttribute("mensaje", "❌ Error al insertar: " + e.getMessage());
            request.getRequestDispatcher("resultado.jsp").forward(request, response);
        }
    }
}
