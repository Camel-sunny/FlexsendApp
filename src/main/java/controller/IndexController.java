package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;
import config.ThymeleafConfig;

import java.io.IOException;

@WebServlet(name = "IndexController", urlPatterns = {"/", "/index"})
public class IndexController extends HttpServlet {

    private TemplateEngine templateEngine;

    @Override
    public void init() throws ServletException {
        this.templateEngine = ThymeleafConfig.getTemplateEngine();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        // Ici on passe juste un Context 
        Context ctx = new Context();
        ctx.setVariable("message", "Bienvenue sur FlexSend !");

        templateEngine.process("index", ctx, response.getWriter());
    }
}

