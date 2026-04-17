<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ include file="header.jsp" %>

<div class="card fade-in" style="max-width:520px;">
    <h2 style="font-size:1rem; font-weight:600; margin-bottom:1.2rem;">Modifier le compte</h2>

    <c:if test="${not empty error}">
        <div class="alert-error">${error}</div>
    </c:if>

    <form action="${pageContext.request.contextPath}/edit" method="post">
        <input type="hidden" name="id" value="${user.id}">
        <div class="form-group">
            <label for="nom">Nom</label>
            <input type="text" id="nom" name="nom" value="${user.nom}" placeholder="Ex : Ndiaye" required>
        </div>
        <div class="form-group">
            <label for="prenom">Pr&eacute;nom</label>
            <input type="text" id="prenom" name="prenom" value="${user.prenom}" placeholder="Ex : Moussa" required>
        </div>
        <div class="form-group">
            <label for="login">Login</label>
            <input type="text" id="login" name="login" value="${user.login}" placeholder="Ex : moussa" required>
        </div>
        <div class="form-group">
            <label for="password">Mot de passe</label>
            <input type="password" id="password" name="password" value="${user.password}" placeholder="Mot de passe" required>
        </div>
        <div style="display:flex; gap:8px; margin-top:1.4rem;">
            <button type="submit" class="btn btn-primary">Enregistrer</button>
            <a href="${pageContext.request.contextPath}/list" class="btn btn-secondary">Annuler</a>
        </div>
    </form>
</div>

<%@ include file="footer.jsp" %>
