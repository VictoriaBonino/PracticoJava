package com.java.servlets.DocumentoClinico;

import com.java.services.DocumentoClinico.DocumentoClinicoServiceLocal;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/documentos")
public class ListarDocumentosServlet extends HttpServlet {

    @EJB
    private DocumentoClinicoServiceLocal service;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String q = req.getParameter("q");
        if (q != null && !q.isBlank()) {
            req.setAttribute("documentos", service.buscarPorTitulo(q));
            req.setAttribute("q", q);
        } else {
            req.setAttribute("documentos", service.listar());
        }
        req.getRequestDispatcher("/DocumentoClinico/listarDocumentos.jsp").forward(req, resp);
    }
}
