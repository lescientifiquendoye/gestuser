<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ include file="header.jsp" %>

<div class="card fade-in" style="max-width:520px;">
    <h2 style="font-size:1rem; font-weight:600; margin-bottom:1.2rem;">Nouveau compte utilisateur</h2>

    <c:if test="${not empty error}">
        <div class="alert-error">${error}</div>
    </c:if>

    <form action="${pageContext.request.contextPath}/add" method="post">
        <div class="form-group">
            <label for="nom">Nom</label>
            <input type="text" id="nom" name="nom" placeholder="Ex : Ndiaye" value="${param.nom}" required>
        </div>
        <div class="form-group">
            <label for="prenom">Pr&eacute;nom</label>
            <input type="text" id="prenom" name="prenom" placeholder="Ex : Moussa" value="${param.prenom}" required>
        </div>
        <div class="form-group">
            <label for="login">Login</label>
            <input type="text" id="login" name="login" placeholder="Ex : moussa" value="${param.login}" required>
        </div>
        <div class="form-group">
            <label for="password">Mot de passe</label>
            <input type="password" id="password" name="password" placeholder="Mot de passe" required>
        </div>
        <div style="display:flex; gap:8px; margin-top:1.4rem;">
            <button type="submit" class="btn btn-primary">Cr&eacute;er le compte</button>
            <a href="${pageContext.request.contextPath}/list" class="btn btn-secondary">Annuler</a>
        </div>
    </form>
</div>

<%@ include file="footer.jsp" %>
