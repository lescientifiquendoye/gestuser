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

    <!-- SIDEBAR -->
    <div class="sidebar">
        <div class="logo">
            <div class="logo-brand">&#128101;&nbsp; GESTION DES UTILISATEURS</div>
        </div>

        <div class="nav-links">
            <a href="${pageContext.request.contextPath}/list" class="nav-item" data-path="/list">
                <span class="nav-icon">&#128101;</span> Utilisateurs
            </a>
            <a href="${pageContext.request.contextPath}/add" class="nav-item" data-path="/add">
                <span class="nav-icon">&#10133;</span> Nouveau
            </a>
        </div>
    </div>

    <!-- MAIN CONTENT WRAPPER -->
    <div class="main-content">

        <!-- TOPBAR -->
        <div class="topbar">
            <span class="topbar-title">${not empty pageTitle ? pageTitle : 'Tableau de bord'}</span>
            <div class="topbar-right">
                <span class="topbar-date">
                    <%= new SimpleDateFormat("EEEE d MMMM yyyy", Locale.FRENCH).format(new Date()) %>
                </span>
                <div class="admin-info" style="text-align:right;">
                    <strong>Administrateur</strong>
                    <span>Admin</span>
                </div>
                <div class="admin-avatar">AD</div>
            </div>
        </div>

        <!-- DYNAMIC CONTENT START -->
        <div class="content-wrapper">
