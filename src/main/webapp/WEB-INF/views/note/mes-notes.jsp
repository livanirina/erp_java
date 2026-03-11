<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="../layout/header.jsp" %>

<h2 class="fw-bold mb-4"><i class="bi bi-star me-2 text-warning"></i>Mes Notes</h2>

<div class="card">
    <div class="card-header bg-warning py-3 d-flex justify-content-between">
        <span class="fw-semibold text-dark"><i class="bi bi-journal me-2"></i>Relevé de notes</span>
        <span class="badge bg-dark">${notes.size()} note(s)</span>
    </div>
    <div class="card-body p-0">
        <c:choose>
            <c:when test="${empty notes}">
                <div class="text-center py-5 text-muted">
                    <i class="bi bi-inbox fs-1 d-block mb-2"></i>
                    Aucune note disponible pour le moment.
                </div>
            </c:when>
            <c:otherwise>
                <div class="table-responsive">
                    <table class="table table-hover mb-0 align-middle">
                        <thead class="table-light">
                        <tr>
                            <th>Matière</th>
                            <th>Coefficient</th>
                            <th>Note /20</th>
                            <th>Statut</th>
                            <th>Commentaire</th>
                        </tr>
                        </thead>
                        <tbody>
                        <c:set var="total" value="0"/>
                        <c:set var="count" value="0"/>
                        <c:forEach var="n" items="${notes}">
                            <tr>
                                <td class="fw-semibold">${n.matiere.nom}</td>
                                <td>${n.matiere.coefficient}</td>
                                <td>
                                    <span class="fw-bold fs-5 ${n.valeur >= 10 ? 'text-success' : 'text-danger'}">
                                        ${n.valeur}
                                    </span>
                                </td>
                                <td><span class="badge statut-${n.statut}">${n.statut}</span></td>
                                <td class="text-muted small">${not empty n.commentaire ? n.commentaire : '—'}</td>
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
