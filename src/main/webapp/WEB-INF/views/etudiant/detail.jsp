<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="../layout/header.jsp" %>

<div class="d-flex justify-content-between align-items-center mb-4">
    <h2 class="fw-bold mb-0"><i class="bi bi-person-badge me-2 text-primary"></i>Détail Étudiant</h2>
    <div class="d-flex gap-2">
        <a href="${pageContext.request.contextPath}/etudiants/modifier/${etudiant.id}" class="btn btn-warning"><i class="bi bi-pencil me-1"></i>Modifier</a>
        <a href="${pageContext.request.contextPath}/etudiants" class="btn btn-outline-secondary"><i class="bi bi-arrow-left me-1"></i>Retour</a>
    </div>
</div>

<div class="row g-4">
    <div class="col-md-6">
        <div class="card h-100 p-4">
            <h5 class="fw-bold mb-3 text-primary"><i class="bi bi-person-circle me-2"></i>Informations</h5>
            <dl class="row mb-0">
                <dt class="col-5 text-muted">N° Inscription</dt><dd class="col-7"><span class="badge bg-primary">${etudiant.numeroInscription}</span></dd>
                <dt class="col-5 text-muted">Nom complet</dt><dd class="col-7 fw-semibold">${etudiant.nom} ${etudiant.prenom}</dd>
                <dt class="col-5 text-muted">Email</dt><dd class="col-7">${etudiant.email}</dd>
                <dt class="col-5 text-muted">Téléphone</dt><dd class="col-7">${not empty etudiant.telephone ? etudiant.telephone : '—'}</dd>
                <dt class="col-5 text-muted">Date naissance</dt><dd class="col-7">${not empty etudiant.dateNaissance ? etudiant.dateNaissance : '—'}</dd>
                <dt class="col-5 text-muted">Filière</dt>
                <dd class="col-7"><c:choose><c:when test="${not empty etudiant.filiere}"><span class="badge bg-success">${etudiant.filiere.nom}</span></c:when><c:otherwise>—</c:otherwise></c:choose></dd>
            </dl>
        </div>
    </div>
    <div class="col-md-6">
        <div class="card h-100 p-4">
            <h5 class="fw-bold mb-3 text-warning"><i class="bi bi-journal-text me-2"></i>Notes</h5>
            <c:choose>
                <c:when test="${empty etudiant.notes}"><p class="text-muted">Aucune note enregistrée.</p></c:when>
                <c:otherwise>
                    <table class="table table-sm"><thead><tr><th>Matière</th><th>Note</th><th>Statut</th></tr></thead>
                    <tbody>
                    <c:forEach var="n" items="${etudiant.notes}">
                        <tr>
                            <td>${n.matiere.nom}</td>
                            <td class="fw-bold ${n.valeur >= 10 ? 'text-success' : 'text-danger'}">${n.valeur}/20</td>
                            <td><span class="badge statut-${n.statut}" style="font-size:.7rem;">${n.statut}</span></td>
                        </tr>
                    </c:forEach>
                    </tbody></table>
                </c:otherwise>
            </c:choose>
        </div>
    </div>
</div>
<%@ include file="../layout/footer.jsp" %>
