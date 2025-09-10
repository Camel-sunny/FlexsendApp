<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Inscription Livreur</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f4f4f4; }
        .form-container { width: 400px; margin: 50px auto; background: white; padding: 20px; border-radius: 10px; box-shadow: 0 2px 5px rgba(0,0,0,0.2); }
        input, button { width: 100%; padding: 10px; margin: 8px 0; border: 1px solid #ccc; border-radius: 5px; }
        button { background: #28a745; color: white; border: none; cursor: pointer; }
        button:hover { background: #218838; }
        .message { color: green; font-weight: bold; }
    </style>
</head>
<body>
    <div class="form-container">
        <h2>Inscription Livreur</h2>
        <form action="Livreur_succes.jsp" method="post">
            <input type="text" name="nom" placeholder="Nom" required />
            <input type="text" name="prenom" placeholder="Prénom" required />
            <input type="email" name="email" placeholder="Email" required />
            <input type="password" name="motDePasse" placeholder="Mot de passe" required />
            <input type="text" name="telephone" placeholder="Téléphone" required />
            <button type="submit">S'inscrire</button>
        </form>
        <p class="message">${message}</p>
    </div>
</body>
</html>
