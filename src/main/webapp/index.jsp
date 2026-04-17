<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="service.UserService" %>
<%@ include file="WEB-INF/header.jsp" %>

<div class="stats-grid fade-in">
    <div class="stat-card">
        <p>Utilisateurs</p>
        <h3><%= UserService.getAllUsers().size() %></h3>
    </div>
    <div class="stat-card">
        <p>Comptes suspendus</p>
        <h3>0</h3>
    </div>
    <div class="stat-card">
        <p>Croissance mensuelle</p>
        <h3>+12%</h3>
    </div>
</div>

<div class="card fade-in">
    <div style="display:flex; justify-content:space-between; align-items:center; margin-bottom:1rem;">
        <h3 style="font-size:1rem; font-weight:600;">Activit&eacute; r&eacute;cente</h3>
        <a href="${pageContext.request.contextPath}/list" class="btn btn-secondary btn-sm">Voir tout</a>
    </div>
    <p style="color:var(--text-muted); line-height:1.6;">
        Bienvenue, <strong>${sessionScope.currentUser.prenom}</strong>.
        Utilisez le menu lat&eacute;ral pour g&eacute;rer les utilisateurs.
    </p>
</div>

<%@ include file="WEB-INF/footer.jsp" %>
