package com.codegnan.web;

import java.io.IOException;

import com.codegnan.model.Player;
import com.codegnan.service.PlayerService;
import com.codegnan.service.PlayerServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/edit-player")
public class EditPlayerServlet extends HttpServlet {

    private PlayerService service = new PlayerServiceImpl();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int pid = Integer.parseInt(req.getParameter("pid"));

        req.setAttribute("player", service.getPlayer(pid));
        req.getRequestDispatcher("edit-player.jsp").forward(req, resp);
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        Player p = new Player(
                Integer.parseInt(req.getParameter("pid")),
                req.getParameter("pname"),
                Integer.parseInt(req.getParameter("page")),
                req.getParameter("pteam")
        );

        service.updatePlayer(p);

        resp.sendRedirect("players");
    }
}
