<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ include file="header.jsp" %>

<div class="card fade-in" style="max-width: 560px;">
    <h2 style="font-size:1.2rem; margin-bottom: 6px;">Modifier le compte</h2>
    <p style="margin-bottom: 24px; color: var(--text-muted); font-size:0.9rem;">Mettez &agrave; jour les informations de l'utilisateur.</p>

    <c:if test="${not empty error}">
        <div class="alert-error">&#9888; ${error}</div>
    </c:if>

    <form action="${pageContext.request.contextPath}/edit" method="post">
        <input type="hidden" name="id" value="${user.id}">

        <div class="form-group">
            <label for="nom">Nom</label>
            <div class="input-wrapper">
                <span class="input-icon">&#128100;</span>
                <input type="text" id="nom" name="nom" value="${user.nom}" placeholder="Ex: Ndiaye" required>
            </div>
        </div>

        <div class="form-group">
            <label for="prenom">Pr&eacute;nom</label>
            <div class="input-wrapper">
                <span class="input-icon">&#129489;</span>
                <input type="text" id="prenom" name="prenom" value="${user.prenom}" placeholder="Ex: Moussa" required>
            </div>
        </div>

        <div class="form-group">
            <label for="login">Login</label>
            <div class="input-wrapper">
                <span class="input-icon">&#128273;</span>
                <input type="text" id="login" name="login" value="${user.login}" placeholder="Ex: moussa" required>
            </div>
        </div>

        <div class="form-group">
            <label for="password">Mot de passe</label>
            <div class="input-wrapper">
                <span class="input-icon">&#128274;</span>
                <input type="password" id="password" name="password" value="${user.password}"
                    placeholder="Mot de passe s&eacute;curis&eacute;" required>
            </div>
        </div>

        <div style="display: flex; gap: 10px; margin-top: 28px;">
            <button type="submit" class="btn btn-primary">&#128190; Enregistrer</button>
            <a href="${pageContext.request.contextPath}/list" class="btn btn-secondary">Annuler</a>
        </div>
    </form>
</div>

<%@ include file="footer.jsp" %>
