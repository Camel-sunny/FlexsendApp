package controller;

import entity.Utilisateur;
import service.UtilisateurService;
import config.ThymeleafConfig;
import org.thymeleaf.context.Context;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "UtilisateurController", urlPatterns = {"/login", "/inscription", "/utilisateurs"})
public class UtilisateurController extends HttpServlet {
    private UtilisateurService utilisateurService = new UtilisateurService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        String path = req.getServletPath();
        Context ctx = new Context();

        switch (path) {
            case "/login":
                ThymeleafConfig.getTemplateEngine().process("login.html", ctx, resp.getWriter());
                break;

            case "/inscription":
                ThymeleafConfig.getTemplateEngine().process("inscription.html", ctx, resp.getWriter());
                break;

            case "/utilisateurs":
                List<Utilisateur> utilisateurs = utilisateurService.listerUtilisateurs();
                ctx.setVariable("utilisateurs", utilisateurs);
                ThymeleafConfig.getTemplateEngine().process("utilisateurs.html", ctx, resp.getWriter());
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String path = req.getServletPath();

        if (path.equals("/login")) {
            String email = req.getParameter("email");
            String password = req.getParameter("password");
            Utilisateur user = utilisateurService.login(email, password);

            if (user != null) {
                req.getSession().setAttribute("user", user);
                if ("CLIENT".equals(user.getRole())) {
                    resp.sendRedirect("dashboard_client");
                } else {
                    resp.sendRedirect("dashboard_livreur");
                }
            } else {
                resp.sendRedirect("login?error");
            }

        } else if (path.equals("/inscription")) {
            Utilisateur utilisateur = new Utilisateur();
            utilisateur.setNom(req.getParameter("nom"));
            utilisateur.setPrenom(req.getParameter("prenom"));
            utilisateur.setEmail(req.getParameter("email"));
            utilisateur.setMotDePasse(req.getParameter("motDePasse"));
            utilisateur.setRole(req.getParameter("role"));

            utilisateurService.inscrireUtilisateur(utilisateur);
            resp.sendRedirect("login");
        }
    }
}
