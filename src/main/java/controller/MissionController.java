package controller;

import entity.Mission;
import service.MissionService;
import config.ThymeleafConfig;
import org.thymeleaf.context.Context;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "MissionController", urlPatterns = {
        "/creer_mission", "/missions_liste", "/supprimer_mission", "/accepter_mission"
})
public class MissionController extends HttpServlet {
    private MissionService missionService = new MissionService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String path = req.getServletPath();
        Context ctx = new Context();

        if (path.equals("/missions_liste")) {
            List<Mission> missions = missionService.getAllMissions();
            ctx.setVariable("missions", missions);
            ThymeleafConfig.getTemplateEngine().process("missions_liste.html", ctx, resp.getWriter());
        } else if (path.equals("/creer_mission")) {
            ThymeleafConfig.getTemplateEngine().process("creer_mission.html", ctx, resp.getWriter());
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String path = req.getServletPath();

        if (path.equals("/creer_mission")) {
            Mission mission = new Mission();
            mission.setDescription(req.getParameter("description"));
            mission.setAdresseDepart(req.getParameter("adresseDepart"));
            mission.setAdresseArrivee(req.getParameter("adresseArrivee"));
            mission.setClientId(Integer.parseInt(req.getParameter("clientId")));
            mission.setStatut("EN_ATTENTE");

            missionService.creerMission(mission);
            resp.sendRedirect("missions_liste");
        } else if (path.equals("/supprimer_mission")) {
            int id = Integer.parseInt(req.getParameter("id"));
            missionService.supprimerMission(id);
            resp.sendRedirect("missions_liste");
        } else if (path.equals("/accepter_mission")) {
            int missionId = Integer.parseInt(req.getParameter("missionId"));
            int livreurId = Integer.parseInt(req.getParameter("livreurId"));
            missionService.accepterMission(missionId, livreurId);
            resp.sendRedirect("dashboard_livreur");
        }
    }
}
