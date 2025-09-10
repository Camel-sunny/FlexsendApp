<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.flexsend.model.Mission" %>
<html>
<head>
    <title>Liste des missions</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
<h2>Liste des missions</h2>

<a href="Mission_form.jsp">Créer une nouvelle mission</a><br><br>

<table border="1" cellpadding="8">
    <tr>
        <th>ID</th>
        <th>Description</th>
        <th>Adresse départ</th>
        <th>Adresse arrivée</th>
        <th>Statut</th>
        <th>Client</th>
        <th>Livreur</th>
        <th>Date création</th>
    </tr>

    <%
        List<Mission> missions = (List<Mission>) request.getAttribute("missions");
        if (missions != null) {
            for (Mission m : missions) {
    %>
    <tr>
        <td><%= m.getId() %></td>
        <td><%= m.getDescription() %></td>
        <td><%= m.getAdresseDepart() %></td>
        <td><%= m.getAdresseArrivee() %></td>
        <td><%= m.getStatut() %></td>
        <td><%= m.getClientId() %></td>
        <td><%= m.getLivreurId() != null ? m.getLivreurId() : "-" %></td>
        <td><%= m.getDateCreation() %></td>
    </tr>
    <%
            }
        }
    %>
</table>

</body>
</html>
