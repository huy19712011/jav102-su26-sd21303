package org.example.jav102su26sd21303.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import org.example.jav102su26sd21303.entity.Drink;
import org.example.jav102su26sd21303.repository.CategoryRepository;
import org.example.jav102su26sd21303.repository.DrinkRepository;
import org.example.jav102su26sd21303.service.CategoryService;
import org.example.jav102su26sd21303.service.DrinkService;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "DrinkServlet", value = {
        "/drinks"
})
public class DrinkServlet extends HttpServlet {

    private DrinkService drinkService;
    private CategoryService categoryService;

    @Override
    public void init() {

        this.drinkService = new DrinkService(new DrinkRepository());
        this.categoryService = new CategoryService(new CategoryRepository());
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String path = request.getServletPath();

        switch (path) {

            case "/drinks":
                listDrinks(request, response);
                break;
        }
    }

    private void listDrinks(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        List<Drink> drinks = drinkService.getAll();

        request.setAttribute("drinks", drinks);

        request.getRequestDispatcher("/views/drinkList.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

    }
}