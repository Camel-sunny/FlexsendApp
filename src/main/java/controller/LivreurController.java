package controller;

import entity.Livreur;
import entity.Mission;
import service.LivreurService;
import config.ThymeleafConfig;
import org.thymeleaf.context.Context;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet(name = "LivreurController", urlPatterns = {
        "/dashboard_livreur", "/mes_missions", "/inscrire_livreur"
})
public class LivreurController extends HttpServlet {
    private LivreurService livreurService = new LivreurService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String path = req.getServletPath();
        Context ctx = new Context();

        if (path.equals("/dashboard_livreur")) {
            List<Mission> missions = livreurService.getMissionsByLivreur(((Livreur) req.getSession().getAttribute("user")).getId());
            ctx.setVariable("missions", missions);
            ThymeleafConfig.getTemplateEngine().process("dashboard_livreur.html", ctx, resp.getWriter());
        } else if (path.equals("/mes_missions")) {
            Livreur livreur = (Livreur) req.getSession().getAttribute("user");
            List<Mission> missions = livreurService.getMissionsByLivreur(livreur.getId());
            ctx.setVariable("missions", missions);
            ThymeleafConfig.getTemplateEngine().process("missions_livreur.html", ctx, resp.getWriter());
        } else if (path.equals("/inscrire_livreur")) {
            ThymeleafConfig.getTemplateEngine().process("inscription.html", ctx, resp.getWriter());
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String path = req.getServletPath();

        if (path.equals("/inscrire_livreur")) {
            Livreur livreur = new Livreur();
            livreur.setNom(req.getParameter("nom"));
            livreur.setEmail(req.getParameter("email"));
            livreur.setMotDePasse(req.getParameter("motDePasse"));

            try {
                livreurService.inscrire(livreur);
                resp.sendRedirect("login");
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
