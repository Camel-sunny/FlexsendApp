<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Connexion - FlexSend</title>
</head>
<body>
    <h2>Connexion</h2>
    <form action="utilisateur" method="post">
        <input type="hidden" name="action" value="login" />
        Email: <input type="text" name="email" /><br/>
        Mot de passe: <input type="password" name="motDePasse" /><br/>
        <button type="submit">Se connecter</button>
    </form>
    <p>Pas encore de compte ? <a href="inscription.jsp">Inscrivez-vous</a></p>
</body>
</html>
