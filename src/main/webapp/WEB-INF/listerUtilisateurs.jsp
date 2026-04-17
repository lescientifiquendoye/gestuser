<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ include file="header.jsp" %>

<div class="card fade-in">
    <div style="display:flex; justify-content:space-between; align-items:center; margin-bottom:1rem;">
        <h3 style="font-size:1rem; font-weight:600;">Liste des utilisateurs</h3>
        <a href="${pageContext.request.contextPath}/add" class="btn btn-primary btn-sm">Ajouter</a>
    </div>

    <table>
        <thead>
            <tr>
                <th>Nom</th>
                <th>Pr&eacute;nom</th>
                <th>Login</th>
                <th>Statut</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="user" items="${users}">
                <tr>
                    <td>${user.nom}</td>
                    <td>${user.prenom}</td>
                    <td>${user.login}</td>
                    <td><span class="badge badge-success">Actif</span></td>
                    <td>
                        <div style="display:flex; gap:6px;">
                            <a href="${pageContext.request.contextPath}/edit?id=${user.id}"
                               class="btn btn-sm btn-secondary">Modifier</a>
                            <a href="${pageContext.request.contextPath}/delete?id=${user.id}"
                               class="btn btn-sm btn-danger"
                               onclick="return confirm('Supprimer cet utilisateur ?')">Supprimer</a>
                        </div>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>

    <c:if test="${empty users}">
        <div class="empty-state">
            <p>Aucun utilisateur trouv&eacute;. <a href="${pageContext.request.contextPath}/add">Ajouter le premier.</a></p>
        </div>
    </c:if>
</div>

<%@ include file="footer.jsp" %>
