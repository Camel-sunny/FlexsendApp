<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Créer une mission</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
<h2>Créer une mission</h2>
<form action="mission_list.jsp" method="post">
    <label>Description :</label><br>
    <input type="text" name="description" required><br><br>

    <label>Adresse de départ :</label><br>
    <input type="text" name="adresseDepart" required><br><br>

    <label>Adresse d'arrivée :</label><br>
    <input type="text" name="adresseArrivee" required><br><br>

    <label>ID Client :</label><br>
    <input type="number" name="clientId" required><br><br>

    <button type="submit">Créer</button>
</form>

<a href="mission_list.jsp">Voir toutes les missions</a>
</body>
</html>
