package com.java.servlets.TrabajadorSalud;

import java.io.IOException;

import com.java.entities.TrabajadorSalud;
import com.java.services.TrabajadorSalud.TrabajadorSaludService;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/trabajadores/crear")
public class CrearTrabajadorServlet extends HttpServlet {

    @EJB
    private TrabajadorSaludService service;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/TrabajadorSalud/crearTrabajadores.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String nombre = req.getParameter("nombre");
        String apellido = req.getParameter("apellido");
        String documento = req.getParameter("documento");
        String especialidad = req.getParameter("especialidad");

        try {
            TrabajadorSalud t = new TrabajadorSalud(nombre, apellido, documento, especialidad);
            service.registrar(t);
            resp.sendRedirect(req.getContextPath() + "/trabajadores");
        } catch (Exception e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("/TrabajadorSalud/crearTrabajadores.jsp").forward(req, resp);
        }
    }
}
