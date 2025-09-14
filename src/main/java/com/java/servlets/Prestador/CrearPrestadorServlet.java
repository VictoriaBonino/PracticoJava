package com.java.servlets.Prestador;

import com.java.entities.PrestadorSalud;
import com.java.services.Prestador.PrestadorServiceLocal;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.time.LocalDate;

@WebServlet("/prestadores/crear")
public class CrearPrestadorServlet extends HttpServlet {

    @EJB
    private PrestadorServiceLocal service;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/Prestador/crearPrestador.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String razonSocial = req.getParameter("razonSocial");
        String numeroRegistroStr = req.getParameter("numeroRegistro");
        String fechaRegistroStr = req.getParameter("fechaRegistro");

        PrestadorSalud prestador = new PrestadorSalud();
        prestador.setRazonSocial(razonSocial);
        prestador.setNumeroRegistro(Long.parseLong(numeroRegistroStr));
        if (fechaRegistroStr != null && !fechaRegistroStr.isBlank()) {
            prestador.setFechaHabilitacion(LocalDate.parse(fechaRegistroStr));
        }

        try {
            service.crear(prestador);
            resp.sendRedirect(req.getContextPath() + "/prestadores");
        } catch (Exception e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("/Prestador/crearPrestador.jsp").forward(req, resp);
        }
    }
}
