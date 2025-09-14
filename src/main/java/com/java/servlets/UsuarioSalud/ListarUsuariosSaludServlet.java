package com.java.servlets.UsuarioSalud;

import com.java.services.UsuarioSalud.UsuarioSaludServiceLocal;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/usuarios")
public class ListarUsuariosSaludServlet extends HttpServlet {

    @EJB
    private UsuarioSaludServiceLocal service;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String numero = req.getParameter("q");
        if (numero != null && !numero.trim().isEmpty()) {
            req.setAttribute("usuarios", service.buscarPorNumeroUsuario(numero));
            req.setAttribute("q", numero);
        } else {
            req.setAttribute("usuarios", service.listar());
        }
        req.getRequestDispatcher("UsuarioSalud/listarUsuarios.jsp").forward(req, resp);
    }
}
