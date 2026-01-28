package com.codegnan.web;

import java.io.IOException;

import com.codegnan.service.PlayerService;
import com.codegnan.service.PlayerServiceImpl;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/delete-player")
public class DeletePlayerServlet extends HttpServlet {

    private PlayerService service = new PlayerServiceImpl();

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        int pid = Integer.parseInt(req.getParameter("pid"));

        service.deletePlayer(pid);

        resp.sendRedirect("players");
    }
}
