<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="../layout/header.jsp" %>

<div class="d-flex justify-content-between align-items-center mb-4">
    <h2 class="fw-bold mb-0"><i class="bi bi-people-fill me-2" style="color:#7c3aed;"></i>Gestion des Utilisateurs</h2>
    <a href="${pageContext.request.contextPath}/utilisateurs/nouveau" class="btn" style="background:#7c3aed;color:#fff;">
        <i class="bi bi-plus-lg me-1"></i>Nouvel Utilisateur
    </a>
</div>

<div class="card">
    <div class="card-header py-3 text-white d-flex justify-content-between" style="background:#7c3aed;">
        <span class="fw-semibold"><i class="bi bi-table me-2"></i>Comptes utilisateurs</span>
        <span class="badge bg-light text-dark">${utilisateurs.size()} utilisateur(s)</span>
    </div>
    <div class="card-body p-0">
        <div class="table-responsive">
            <table class="table table-hover mb-0 align-middle">
                <thead class="table-light">
                <tr><th>#</th><th>Nom complet</th><th>Username</th><th>Email</th><th>Rôle</th><th>Statut</th><th>Créé le</th><th class="text-center">Actions</th></tr>
                </thead>
                <tbody>
                <c:forEach var="u" items="${utilisateurs}" varStatus="s">
                    <tr class="${!u.enabled ? 'table-secondary' : ''}">
                        <td class="text-muted">${s.count}</td>
                        <td class="fw-semibold">${u.nom} ${u.prenom}</td>
                        <td><code>${u.username}</code></td>
                        <td class="text-muted small">${u.email}</td>
                        <td>
                            <span class="badge
                                ${u.role.name() == 'ROLE_RESPONSABLE' ? 'badge-role-RESPONSABLE' :
                                  u.role.name() == 'ROLE_ENSEIGNANT'  ? 'badge-role-ENSEIGNANT'  :
                                                                         'badge-role-ETUDIANT'}">
                                ${u.roleLibelle}
                            </span>
                        </td>
                        <td>
                            <c:choose>
                                <c:when test="${u.enabled}"><span class="badge bg-success">Actif</span></c:when>
                                <c:otherwise><span class="badge bg-secondary">Inactif</span></c:otherwise>
                            </c:choose>
                        </td>
                        <td class="text-muted small">${u.dateCreation != null ? u.dateCreation.toLocalDate() : '—'}</td>
                        <td class="text-center">
                            <a href="${pageContext.request.contextPath}/utilisateurs/modifier/${u.id}" class="btn btn-sm btn-outline-warning me-1"><i class="bi bi-pencil"></i></a>
                            <a href="${pageContext.request.contextPath}/utilisateurs/toggle/${u.id}" class="btn btn-sm btn-outline-secondary me-1" title="${u.enabled ? 'Désactiver' : 'Activer'}">
                                <i class="bi bi-${u.enabled ? 'toggle-on' : 'toggle-off'}"></i>
                            </a>
                            <a href="${pageContext.request.contextPath}/utilisateurs/supprimer/${u.id}" class="btn btn-sm btn-outline-danger" onclick="return confirm('Supprimer ?')"><i class="bi bi-trash"></i></a>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </div>
    </div>
</div>
<%@ include file="../layout/footer.jsp" %>
