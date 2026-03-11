<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="../layout/header.jsp" %>

<h2 class="fw-bold mb-4"><i class="bi bi-clock-history me-2 text-secondary"></i>Historique des Opérations</h2>

<div class="card">
    <div class="card-header bg-secondary text-white py-3 d-flex justify-content-between">
        <span class="fw-semibold">50 dernières opérations</span>
        <span class="badge bg-light text-secondary">${operations.size()} entrée(s)</span>
    </div>
    <div class="card-body p-0">
        <c:choose>
            <c:when test="${empty operations}"><div class="text-center py-5 text-muted">Aucune opération enregistrée.</div></c:when>
            <c:otherwise>
                <div class="table-responsive">
                    <table class="table table-hover mb-0 align-middle table-sm">
                        <thead class="table-light">
                        <tr><th>Date</th><th>Action</th><th>Entité</th><th>ID</th><th>Utilisateur</th><th>Rôle</th><th>Détails</th></tr>
                        </thead>
                        <tbody>
                        <c:forEach var="op" items="${operations}">
                            <tr>
                                <td class="text-muted small">${op.dateOperation}</td>
                                <td>
                                    <span class="badge
                                        ${op.action == 'CREATE' ? 'bg-success' :
                                          op.action == 'DELETE' ? 'bg-danger' :
                                          op.action == 'VALIDER' ? 'bg-primary' :
                                          op.action == 'ANNULER' ? 'bg-warning text-dark' :
                                          op.action == 'LOGIN' || op.action == 'REGISTER' ? 'bg-info' :
                                          'bg-secondary'}">
                                        ${op.action}
                                    </span>
                                </td>
                                <td class="fw-semibold small">${op.entite}</td>
                                <td class="text-muted small">${op.entiteId != null ? '#'.concat(op.entiteId) : '—'}</td>
                                <td><code class="small">${op.utilisateurUsername}</code></td>
                                <td class="text-muted small">${op.utilisateurRole}</td>
                                <td class="text-muted small">${op.details}</td>
                            </tr>
                        </c:forEach>
                        </tbody>
                    </table>
                </div>
            </c:otherwise>
        </c:choose>
    </div>
</div>
<%@ include file="../layout/footer.jsp" %>
