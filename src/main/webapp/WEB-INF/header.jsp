<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="java.text.SimpleDateFormat, java.util.Date, java.util.Locale" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>GestUser - ${not empty pageTitle ? pageTitle : 'Dashboard'}</title>
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&display=swap" rel="stylesheet">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/global.css">
</head>
<body>

    <div class="sidebar">
        <div class="logo">
            <div class="logo-brand">Gestion des utilisateurs</div>
        </div>
        <nav class="nav-links">
            <a href="${pageContext.request.contextPath}/list" class="nav-item" data-path="/list">Utilisateurs</a>
            <a href="${pageContext.request.contextPath}/add"  class="nav-item" data-path="/add">Ajouter un utilisateur</a>
        </nav>

        <!-- Utilisateur connecté en bas de la sidebar -->
        <div style="margin-top: auto; padding-top: 1rem; border-top: 1px solid var(--border);">
            <div style="font-size:0.82rem; font-weight:600; color:var(--text);">
                ${sessionScope.currentUser.prenom} ${sessionScope.currentUser.nom}
            </div>
            <div style="font-size:0.78rem; color:var(--text-muted); margin-bottom:0.6rem;">
                @${sessionScope.currentUser.login}
            </div>
            <a href="${pageContext.request.contextPath}/logout" class="btn btn-secondary btn-sm" style="width:100%; justify-content:center;">
                D&eacute;connexion
            </a>
        </div>
    </div>

    <div class="main-content">
        <div class="topbar">
            <span class="topbar-title">${not empty pageTitle ? pageTitle : 'Tableau de bord'}</span>
            <div class="topbar-right">
                <%= new SimpleDateFormat("d MMMM yyyy", Locale.FRENCH).format(new Date()) %>
            </div>
        </div>

        <div class="content-wrapper">
