package com.java.servlets.Prestador;

import com.java.services.Prestador.PrestadorServiceLocal;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.time.LocalDate;

@WebServlet("/prestadores")
public class ListarPrestadorServlet extends HttpServlet {

    @EJB
    private PrestadorServiceLocal service;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String fechaParam = req.getParameter("fecha");
        if (fechaParam != null && !fechaParam.trim().isEmpty()) {
            try {
                LocalDate fecha = LocalDate.parse(fechaParam);
                req.setAttribute("prestadores", service.buscarPorFechaHabilitacion(fecha));
                req.setAttribute("fecha", fechaParam);
            } catch (Exception e) {
                req.setAttribute("prestadores", service.listar());
            }
        } else {
            req.setAttribute("prestadores", service.listar());
        }
        req.getRequestDispatcher("/Prestador/listarPrestadores.jsp").forward(req, resp);
    }
}
