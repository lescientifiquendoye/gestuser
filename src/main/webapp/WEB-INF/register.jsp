<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>GestUser - Inscription</title>
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/global.css">
    <style>
        body { display: flex; align-items: center; justify-content: center; min-height: 100vh; background: var(--bg); }
        .auth-box { background: var(--white); border: 1px solid var(--border); border-radius: 8px; padding: 2rem; width: 100%; max-width: 420px; }
        .auth-title { font-size: 1.1rem; font-weight: 600; margin-bottom: 0.3rem; color: var(--text); }
        .auth-subtitle { font-size: 0.85rem; color: var(--text-muted); margin-bottom: 1.5rem; }
        .auth-footer { margin-top: 1.2rem; font-size: 0.85rem; color: var(--text-muted); text-align: center; }
        .auth-footer a { color: var(--primary); font-weight: 500; }
    </style>
</head>
<body>
    <div class="auth-box">
        <div class="auth-title">Cr&eacute;er un compte</div>
        <div class="auth-subtitle">Remplissez le formulaire pour vous inscrire.</div>

        <c:if test="${not empty error}">
            <div class="alert-error">${error}</div>
        </c:if>

        <form action="${pageContext.request.contextPath}/register" method="post">
            <div class="form-group">
                <label for="nom">Nom</label>
                <input type="text" id="nom" name="nom" placeholder="Ex : Ndiaye"
                       value="${not empty form ? form.nom : ''}" required>
            </div>
            <div class="form-group">
                <label for="prenom">Pr&eacute;nom</label>
                <input type="text" id="prenom" name="prenom" placeholder="Ex : Moussa"
                       value="${not empty form ? form.prenom : ''}" required>
            </div>
            <div class="form-group">
                <label for="login">Login</label>
                <input type="text" id="login" name="login" placeholder="Ex : moussa"
                       value="${not empty form ? form.login : ''}" required>
            </div>
            <div class="form-group">
                <label for="password">Mot de passe</label>
                <input type="password" id="password" name="password" placeholder="Mot de passe" required>
            </div>
            <button type="submit" class="btn btn-primary" style="width:100%; justify-content:center;">Cr&eacute;er le compte</button>
        </form>

        <div class="auth-footer">
            D&eacute;j&agrave; un compte ? <a href="${pageContext.request.contextPath}/login">Se connecter</a>
        </div>
    </div>
</body>
</html>
