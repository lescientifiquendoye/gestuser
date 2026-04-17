<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="doa.UserDao" %>
<%@ include file="WEB-INF/header.jsp" %>

<!-- DASHBOARD STATS -->
<div class="stats-grid">
    <div class="stat-card blue fade-in">
        <div class="stat-icon">&#128101;</div>
        <div class="stat-info">
            <h3><%= UserDao.getAll().size() %></h3>
            <p>Utilisateurs actifs</p>
        </div>
    </div>

    <div class="stat-card green fade-in">
        <div class="stat-icon">&#128200;</div>
        <div class="stat-info">
            <h3>+12%</h3>
            <p>Croissance mensuelle</p>
        </div>
    </div>

    <div class="stat-card red fade-in">
        <div class="stat-icon">&#9888;</div>
        <div class="stat-info">
            <h3>0</h3>
            <p>Comptes suspendus</p>
        </div>
    </div>

    <div class="stat-card yellow fade-in">
        <div class="stat-icon">&#11088;</div>
        <div class="stat-info">
            <h3>4.8/5</h3>
            <p>Satisfaction client</p>
        </div>
    </div>
</div>

<div class="card fade-in">
    <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px;">
        <h3 style="font-size:1rem;">&#128343; Activit&eacute; r&eacute;cente</h3>
        <a href="${pageContext.request.contextPath}/list" class="btn btn-sm btn-secondary">Voir tout</a>
    </div>
    <p style="color: var(--text-muted); font-size: 0.93rem; line-height: 1.6;">
        Bienvenue sur votre interface de gestion. Naviguez via le menu lat&eacute;ral pour
        g&eacute;rer vos utilisateurs.
    </p>
    <div style="margin-top: 20px; padding: 16px 18px; background: #f8faff; border-radius: 10px; border-left: 4px solid var(--primary-color); font-size: 0.9rem;">
        <strong>Astuce :</strong> Cliquez sur <em>Utilisateurs</em> dans le menu pour voir et g&eacute;rer tous les comptes.
    </div>
</div>

<%@ include file="WEB-INF/footer.jsp" %>
