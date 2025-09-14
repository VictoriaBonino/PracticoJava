package com.java.servlets.DocumentoClinico;

import com.java.entities.DocumentoClinico;
import com.java.services.DocumentoClinico.DocumentoClinicoServiceLocal;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.time.LocalDate;

@WebServlet("/documentos/crear")
public class CrearDocumentoServlet extends HttpServlet {

    @EJB
    private DocumentoClinicoServiceLocal service;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/DocumentoClinico/crearDocumento.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String titulo = req.getParameter("titulo");
        String descripcion = req.getParameter("descripcion");
        String fechaStr = req.getParameter("fecha");

        DocumentoClinico d = new DocumentoClinico();
        d.setTitulo(titulo);
        d.setDescripcion(descripcion);
        if (fechaStr != null && !fechaStr.isBlank()) {
            d.setFecha(LocalDate.parse(fechaStr)); // formato yyyy-MM-dd del <input type="date">
        }

        service.crear(d);
        resp.sendRedirect(req.getContextPath() + "/documentos"); // vuelve al listado
    }
}
