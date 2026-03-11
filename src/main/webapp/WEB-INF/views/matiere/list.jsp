<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="../layout/header.jsp" %>

<div class="d-flex justify-content-between align-items-center mb-4">
    <h2 class="fw-bold mb-0"><i class="bi bi-book me-2 text-info"></i>Liste des Matières</h2>
    <a href="${pageContext.request.contextPath}/matieres/nouveau" class="btn btn-info text-white">
        <i class="bi bi-plus-lg me-1"></i>Nouvelle Matière
    </a>
</div>

<div class="card mb-4">
    <div class="card-body">
        <form method="get" action="${pageContext.request.contextPath}/matieres" class="d-flex gap-2">
            <input type="text" name="keyword" value="${keyword}" class="form-control" placeholder="Rechercher...">
            <button class="btn btn-outline-info"><i class="bi bi-search"></i></button>
            <c:if test="${not empty keyword}">
                <a href="${pageContext.request.contextPath}/matieres" class="btn btn-outline-secondary"><i class="bi bi-x-lg"></i></a>
            </c:if>
        </form>
    </div>
</div>

<div class="card">
    <div class="card-header bg-info text-white py-3 d-flex justify-content-between">
        <span class="fw-semibold"><i class="bi bi-table me-2"></i>Matières</span>
        <span class="badge bg-light text-info">${matieres.size()} matière(s)</span>
    </div>
    <div class="card-body p-0">
        <c:choose>
            <c:when test="${empty matieres}">
                <div class="text-center py-5 text-muted"><i class="bi bi-inbox fs-1 d-block"></i>Aucune matière.</div>
            </c:when>
            <c:otherwise>
                <div class="table-responsive">
                    <table class="table table-hover mb-0 align-middle">
                        <thead class="table-light">
                        <tr><th>#</th><th>Nom</th><th>Code</th><th>Coefficient</th><th>Enseignant</th><th>Description</th><th class="text-center">Actions</th></tr>
                        </thead>
                        <tbody>
                        <c:forEach var="m" items="${matieres}" varStatus="s">
                            <tr>
                                <td class="text-muted">${s.count}</td>
                                <td class="fw-semibold">${m.nom}</td>
                                <td><c:if test="${not empty m.code}"><span class="badge bg-info">${m.code}</span></c:if></td>
                                <td><span class="badge bg-secondary">×${m.coefficient}</span></td>
                                <td class="text-muted small">
                                    ${m.enseignant != null ? m.enseignant.prenom.concat(' ').concat(m.enseignant.nom) : '—'}
                                </td>
                                <td class="text-muted small">${not empty m.description ? m.description : '—'}</td>
                                <td class="text-center">
                                    <a href="${pageContext.request.contextPath}/matieres/modifier/${m.id}" class="btn btn-sm btn-outline-warning me-1"><i class="bi bi-pencil"></i></a>
                                    <a href="${pageContext.request.contextPath}/matieres/supprimer/${m.id}" class="btn btn-sm btn-outline-danger" onclick="return confirm('Supprimer ?')"><i class="bi bi-trash"></i></a>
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
