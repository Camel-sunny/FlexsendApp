package controller;

import entity.Colis;
import service.ColisService;
import config.ThymeleafConfig;
import org.thymeleaf.context.Context;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "ColisController", urlPatterns = {
        "/creer_colis", "/colis_listes", "/colis_details", "/supprimer_colis"
})
public class ColisController extends HttpServlet {
    private ColisService colisService = new ColisService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String path = req.getServletPath();
        Context ctx = new Context();

        if (path.equals("/colis_listes")) {
            List<Colis> colis = colisService.listerTousColis();
            ctx.setVariable("colis", colis);
            ThymeleafConfig.getTemplateEngine().process("colis_listes.html", ctx, resp.getWriter());
        } else if (path.equals("/creer_colis")) {
            ThymeleafConfig.getTemplateEngine().process("creer_colis.html", ctx, resp.getWriter());
        } else if (path.equals("/colis_details")) {
            int id = Integer.parseInt(req.getParameter("id"));
            Colis colis = colisService.getColisById(id);
            ctx.setVariable("colis", colis);
            ThymeleafConfig.getTemplateEngine().process("colis_details.html", ctx, resp.getWriter());
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String path = req.getServletPath();

        if (path.equals("/creer_colis")) {
            Colis colis = new Colis();
            colis.setId(Integer.parseInt(req.getParameter("nom")));
            colis.setDescription(req.getParameter("description"));
            colis.setMissionId(Integer.parseInt(req.getParameter("missionId")));
            colis.setStatut("EN_ATTENTE");

            colisService.creerColis(colis);
            resp.sendRedirect("colis_listes");
        } else if (path.equals("/supprimer_colis")) {
            int id = Integer.parseInt(req.getParameter("id"));
            colisService.supprimerColis(id);
            resp.sendRedirect("colis_listes");
        }
    }
}
