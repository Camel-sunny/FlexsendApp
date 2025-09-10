<%@ page import="entity.Utilisateur" %>
<%
    Utilisateur user = (Utilisateur) session.getAttribute("utilisateur");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Dashboard - FlexSend</title>
</head>
<body>
    <h2>Bienvenue <%= user.getNom() %> !</h2>
    <p>Votre rôle : <%= user.getRole() %></p>
    <a href="logout.jsp">Déconnexion</a>
</body>
</html>
