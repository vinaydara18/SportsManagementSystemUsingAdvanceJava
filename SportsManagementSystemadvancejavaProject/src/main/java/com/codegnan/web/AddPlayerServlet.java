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

@WebServlet("/add-player")
public class AddPlayerServlet extends HttpServlet {

    private PlayerService service = new PlayerServiceImpl();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.getRequestDispatcher("add-player.jsp").forward(req, resp);
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        Player p = new Player();
        p.setPname(req.getParameter("pname"));
        p.setPage(Integer.parseInt(req.getParameter("page")));
        p.setPteam(req.getParameter("pteam"));

        service.addPlayer(p);

        resp.sendRedirect("players");
    }
}
