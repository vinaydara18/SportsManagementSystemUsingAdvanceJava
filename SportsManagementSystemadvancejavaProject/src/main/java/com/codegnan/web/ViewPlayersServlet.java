package com.codegnan.web;

import java.io.IOException;

import com.codegnan.service.PlayerService;
import com.codegnan.service.PlayerServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/players")
public class ViewPlayersServlet extends HttpServlet {

    private PlayerService service = new PlayerServiceImpl();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setAttribute("players", service.getAllPlayers());
        req.getRequestDispatcher("players.jsp").forward(req, resp);
    }
}
