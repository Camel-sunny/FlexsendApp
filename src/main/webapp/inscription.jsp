<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Inscription - FlexSend</title>
</head>
<body>
    <h2>Inscription</h2>
    <form action="utilisateur" method="post">
        <input type="hidden" name="action" value="inscription" />
        Nom: <input type="text" name="nom" /><br/>
        Prénom: <input type="text" name="prenom" /><br/>
        Email: <input type="email" name="email" /><br/>
        Mot de passe: <input type="password" name="motDePasse" /><br/>
        Téléphone: <input type="text" name="telephone" /><br/>
        Adresse: <input type="text" name="adresse" /><br/>
        Rôle: 
        <select name="role">
            <option value="client">Client</option>
            <option value="livreur">Livreur</option>
            <option value="partenaire">Partenaire</option>
        </select><br/>
        <button type="submit">S'inscrire</button>
    </form>
    <p>Déjà un compte ? <a href="login.jsp">Connectez-vous</a></p>
</body>
</html>
