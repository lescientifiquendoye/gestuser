<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@ include file="header.jsp" %>

<div class="card fade-in">
    <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px;">
        <h3 style="font-size:1.1rem; color: var(--dark-color);">Tous les utilisateurs</h3>
        <a href="${pageContext.request.contextPath}/add" class="btn btn-primary btn-sm">&#10133; Ajouter</a>
    </div>

    <table>
        <thead>
            <tr>
                <th>Utilisateur</th>
                <th>Login</th>
                <th>Statut</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="user" items="${users}">
                <tr>
                    <td>
                        <div class="user-cell">
                            <span class="user-initials">${fn:substring(user.prenom, 0, 1)}${fn:substring(user.nom, 0, 1)}</span>
                            <div>
                                <div style="font-weight:600;">${user.prenom} ${user.nom}</div>
                            </div>
                        </div>
                    </td>
                    <td style="color: var(--text-muted);">@${user.login}</td>
                    <td><span class="badge badge-success"><span class="dot"></span> Actif</span></td>
                    <td>
                        <div style="display: flex; gap: 8px;">
                            <a href="${pageContext.request.contextPath}/edit?id=${user.id}"
                               class="btn btn-sm btn-secondary">&#9999; Modifier</a>
                            <a href="${pageContext.request.contextPath}/delete?id=${user.id}"
                               class="btn btn-sm btn-danger"
                               onclick="return confirm('Supprimer cet utilisateur ?')">&#128465; Supprimer</a>
                        </div>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>

    <c:if test="${empty users}">
        <div class="empty-state">
            <div class="empty-icon">&#128101;</div>
            <p>Aucun utilisateur trouv&eacute;. <a href="${pageContext.request.contextPath}/add">Ajouter le premier.</a></p>
        </div>
    </c:if>
</div>

<%@ include file="footer.jsp" %>
