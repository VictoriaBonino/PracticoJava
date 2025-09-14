package com.java.servlets.TrabajadorSalud;

import java.io.IOException;
import java.util.List;

import com.java.entities.TrabajadorSalud;
import com.java.services.TrabajadorSalud.TrabajadorSaludService;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/trabajadores")
public class ListarTrabajadoresServlet extends HttpServlet {

    @EJB
    private TrabajadorSaludService service;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String query = req.getParameter("q"); // parámetro de búsqueda
        List<TrabajadorSalud> lista;

        if (query != null && !query.isEmpty()) {
            lista = service.listarPorDocumento(query);
        } else {
            lista = service.obtenerTodos();
        }

        req.setAttribute("trabajadores", lista);
        req.getRequestDispatcher("TrabajadorSalud/listarTrabajadores.jsp").forward(req, resp);
    }
}


