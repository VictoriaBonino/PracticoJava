package com.java.servlets.HistoriaClinica;

import com.java.entities.HistoriaClinica;
import com.java.services.HistoriaClinica.HistoriaClinicaServiceLocal;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.time.LocalDate;

@WebServlet("/historias/crear")
public class CrearHistoriaClinicaServlet extends HttpServlet {

    @EJB
    private HistoriaClinicaServiceLocal service;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/HistoriaClinica/crearHistoria.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String paciente = req.getParameter("paciente");
        String fechaAperturaStr = req.getParameter("fechaApertura");
        String fechaUltimaActualizacionStr = req.getParameter("fechaUltimaActualizacion");

        HistoriaClinica historia = new HistoriaClinica();
        historia.setPaciente(paciente);

        if (fechaAperturaStr != null && !fechaAperturaStr.isBlank()) {
            historia.setFechaApertura(LocalDate.parse(fechaAperturaStr)); // yyyy-MM-dd
        }

        if (fechaUltimaActualizacionStr != null && !fechaUltimaActualizacionStr.isBlank()) {
            historia.setFechaUltimaActualizacion(LocalDate.parse(fechaUltimaActualizacionStr)); // yyyy-MM-dd
        }

        service.crear(historia);
        resp.sendRedirect(req.getContextPath() + "/historias"); // vuelve al listado
    }
}
