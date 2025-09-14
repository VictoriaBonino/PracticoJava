package com.java.servlets.HistoriaClinica;

import com.java.services.HistoriaClinica.HistoriaClinicaServiceLocal;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/historias")
public class ListarHistoriasServlet extends HttpServlet {

    @EJB
    private HistoriaClinicaServiceLocal service;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String q = req.getParameter("q");
        if (q != null && !q.isBlank()) {
            req.setAttribute("historias", service.buscarPorPaciente(q));
            req.setAttribute("q", q);
        } else {
            req.setAttribute("historias", service.listar());
        }

        req.getRequestDispatcher("/HistoriaClinica/listarHistorias.jsp").forward(req, resp);
    }
}
