package com.volthread.sayac.servlet;

import com.volthread.sayac.model.OkumaListeDTO;
import com.volthread.sayac.service.OkumaService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

// TODO:Kayıt listeleme sayfası servleti.
// TODO:GET /liste isteğinde tüm okuma kayıtlarını çeker ve liste.jsp'ye forward eder.

@WebServlet("/liste")
public class OkumaListeServlet extends HttpServlet {

    private final OkumaService okumaService = new OkumaService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<OkumaListeDTO> kayitlar = okumaService.tumKayitlariListele();
        req.setAttribute("kayitlar", kayitlar);
        req.getRequestDispatcher("/liste.jsp").forward(req, resp);
    }
}
