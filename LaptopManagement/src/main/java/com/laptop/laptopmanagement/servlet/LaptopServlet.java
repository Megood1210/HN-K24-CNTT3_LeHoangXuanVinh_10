package com.laptop.laptopmanagement.servlet;

import com.laptop.laptopmanagement.model.Laptop;
import com.laptop.laptopmanagement.service.LaptopService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.rmi.ServerException;

public class LaptopServlet extends HttpServlet {
    private LaptopService service = new LaptopService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");

        if (action == null) action = "list";

        switch (action){
            case "add":
                req.getRequestDispatcher("form.jsp").forward(req, resp);
                break;
            case "edit":
                Long id = Long.parseLong(req.getParameter("id"));
                req.setAttribute("laptop",service.findById(id));
                req.getRequestDispatcher("form.jsp").forward(req, resp);
                break;
            case "delete":
                service.delete(Long.parseLong(req.getParameter("id")));
                resp.sendRedirect("laptops");
            default:
                req.setAttribute("list", service.findAll());
                req.getRequestDispatcher("list.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws  ServletException, IOException {
        Long id = Long.parseLong(req.getParameter("id"));
        String modelName = req.getParameter("modelName");
        String brand = req.getParameter("brand");
        double price = Double.parseDouble(req.getParameter("price"));
        int quantity = Integer.parseInt(req.getParameter("quantity"));
        String image = req.getParameter("image");

        Laptop l = new Laptop(id, modelName, brand, price, quantity, image);
        service.save(l);

        resp.sendRedirect("laptops");
    }
}