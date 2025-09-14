package com.java.servlets.UsuarioSalud;

import com.java.entities.UsuarioSalud;
import com.java.services.UsuarioSalud.UsuarioSaludServiceLocal;
import com.java.entities.EstadoUsuarioSalud;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.time.LocalDate;

@WebServlet("/usuarios/crear")
public class CrearUsuarioSaludServlet extends HttpServlet {

    @EJB
    private UsuarioSaludServiceLocal service;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/UsuarioSalud/crearUsuario.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        
        String numeroUsuario = req.getParameter("numeroUsuario");
        String estadoStr = req.getParameter("estado");
        String observaciones = req.getParameter("observaciones");

        UsuarioSalud usuario = new UsuarioSalud();
        usuario.setNumeroUsuario(numeroUsuario);
        usuario.setFechaAlta(LocalDate.now());
        usuario.setEstado(EstadoUsuarioSalud.valueOf(estadoStr));
        usuario.setObservaciones(observaciones);

        try {
            service.crear(usuario);
            resp.sendRedirect(req.getContextPath() + "/usuarios");
        } catch (Exception e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("/UsuarioSalud/crearUsuario.jsp").forward(req, resp);
        }
    }
}
