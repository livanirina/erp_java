<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>
<%@ include file="../layout/header.jsp" %>

<div class="d-flex justify-content-between align-items-center mb-4">
    <h2 class="fw-bold mb-0"><i class="bi bi-journal-text me-2 text-warning"></i>Liste des Notes</h2>
    <sec:authorize access="hasAnyRole('RESPONSABLE','ENSEIGNANT')">
        <a href="${pageContext.request.contextPath}/notes/nouveau" class="btn btn-warning">
            <i class="bi bi-plus-lg me-1"></i>Nouvelle Note
        </a>
    </sec:authorize>
</div>

<div class="card">
    <div class="card-header bg-warning d-flex justify-content-between align-items-center py-3">
        <span class="fw-semibold text-dark"><i class="bi bi-table me-2"></i>Toutes les notes</span>
        <div class="d-flex gap-2">
            <span class="badge bg-secondary">${notes.size()} note(s)</span>
        </div>
    </div>
    <div class="card-body p-0">
        <c:choose>
            <c:when test="${empty notes}">
                <div class="text-center py-5 text-muted"><i class="bi bi-inbox fs-1 d-block mb-2"></i>Aucune note.</div>
            </c:when>
            <c:otherwise>
                <div class="table-responsive">
                    <table class="table table-hover mb-0 align-middle">
                        <thead class="table-light">
                        <tr>
                            <th>#</th>
                            <th>Étudiant</th>
                            <th>Matière</th>
                            <th>Note /20</th>
                            <th>Enseignant</th>
                            <th>Statut</th>
                            <th>Date</th>
                            <th class="text-center">Actions</th>
                        </tr>
                        </thead>
                        <tbody>
                        <c:forEach var="n" items="${notes}" varStatus="s">
                            <tr>
                                <td class="text-muted">${s.count}</td>
                                <td><span class="fw-semibold">${n.etudiant.nom} ${n.etudiant.prenom}</span></td>
                                <td>${n.matiere.nom}
                                    <small class="text-muted">(coef. ${n.matiere.coefficient})</small></td>
                                <td>
                                    <span class="fw-bold fs-5
                                        ${n.valeur >= 10 ? 'text-success' : 'text-danger'}">
                                        ${n.valeur}
                                    </span>
                                </td>
                                <td class="text-muted small">
                                    ${n.enseignant != null ? n.enseignant.prenom.concat(' ').concat(n.enseignant.nom) : '—'}
                                </td>
                                <td>
                                    <span class="badge statut-${n.statut}">${n.statut}</span>
                                </td>
                                <td class="text-muted small">
                                    ${n.dateCreation != null ? n.dateCreation.toLocalDate() : '—'}
                                </td>
                                <td class="text-center">
                                    <%-- Modifier uniquement si EN_COURS --%>
                                    <sec:authorize access="hasAnyRole('RESPONSABLE','ENSEIGNANT')">
                                    <c:if test="${n.statut.name() == 'EN_COURS'}">
                                        <a href="${pageContext.request.contextPath}/notes/modifier/${n.id}"
                                           class="btn btn-sm btn-outline-warning me-1" title="Modifier">
                                            <i class="bi bi-pencil"></i>
                                        </a>
                                        <a href="${pageContext.request.contextPath}/notes/supprimer/${n.id}"
                                           class="btn btn-sm btn-outline-danger me-1"
                                           onclick="return confirm('Supprimer cette note ?')"
                                           title="Supprimer"><i class="bi bi-trash"></i></a>
                                    </c:if>
                                    </sec:authorize>

                                    <%-- Valider / Annuler : RESPONSABLE uniquement --%>
                                    <sec:authorize access="hasRole('RESPONSABLE')">
                                    <c:if test="${n.statut.name() == 'EN_COURS'}">
                                        <a href="${pageContext.request.contextPath}/notes/valider/${n.id}"
                                           class="btn btn-sm btn-success me-1"
                                           onclick="return confirm('Valider cette note ?')"
                                           title="Valider"><i class="bi bi-check-lg"></i></a>
                                    </c:if>
                                    <c:if test="${n.statut.name() != 'ANNULE'}">
                                        <a href="${pageContext.request.contextPath}/notes/annuler/${n.id}"
                                           class="btn btn-sm btn-outline-secondary"
                                           onclick="return confirm('Annuler cette note ?')"
                                           title="Annuler"><i class="bi bi-x-lg"></i></a>
                                    </c:if>
                                    </sec:authorize>
                                </td>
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
