<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>
<%@ include file="layout/header.jsp" %>

<h2 class="fw-bold mb-4"><i class="bi bi-speedometer2 me-2 text-primary"></i>Tableau de Bord</h2>

<div class="row g-4 mb-4">
    <!-- Étudiants -->
    <sec:authorize access="hasAnyRole('RESPONSABLE','ENSEIGNANT')">
    <div class="col-6 col-xl-2">
        <a href="${pageContext.request.contextPath}/etudiants" class="text-decoration-none">
            <div class="card h-100 text-center p-3">
                <i class="bi bi-people-fill fs-1 text-primary mb-2"></i>
                <div class="fs-2 fw-bold text-primary">${totalEtudiants}</div>
                <div class="text-muted small">Étudiants</div>
            </div>
        </a>
    </div>
    <div class="col-6 col-xl-2">
        <a href="${pageContext.request.contextPath}/filieres" class="text-decoration-none">
            <div class="card h-100 text-center p-3">
                <i class="bi bi-diagram-3-fill fs-1 text-success mb-2"></i>
                <div class="fs-2 fw-bold text-success">${totalFilieres}</div>
                <div class="text-muted small">Filières</div>
            </div>
        </a>
    </div>
    <div class="col-6 col-xl-2">
        <a href="${pageContext.request.contextPath}/matieres" class="text-decoration-none">
            <div class="card h-100 text-center p-3">
                <i class="bi bi-book-fill fs-1 text-info mb-2"></i>
                <div class="fs-2 fw-bold text-info">${totalMatieres}</div>
                <div class="text-muted small">Matières</div>
            </div>
        </a>
    </div>
    <div class="col-6 col-xl-2">
        <a href="${pageContext.request.contextPath}/notes" class="text-decoration-none">
            <div class="card h-100 text-center p-3">
                <i class="bi bi-journal-text fs-1 text-warning mb-2"></i>
                <div class="fs-2 fw-bold text-warning">${totalNotes}</div>
                <div class="text-muted small">Notes totales</div>
            </div>
        </a>
    </div>
    </sec:authorize>
    <sec:authorize access="hasRole('RESPONSABLE')">
    <div class="col-6 col-xl-2">
        <a href="${pageContext.request.contextPath}/notes?statut=EN_COURS" class="text-decoration-none">
            <div class="card h-100 text-center p-3">
                <i class="bi bi-hourglass-split fs-1 text-danger mb-2"></i>
                <div class="fs-2 fw-bold text-danger">${notesEnCours}</div>
                <div class="text-muted small">À valider</div>
            </div>
        </a>
    </div>
    <div class="col-6 col-xl-2">
        <a href="${pageContext.request.contextPath}/utilisateurs" class="text-decoration-none">
            <div class="card h-100 text-center p-3">
                <i class="bi bi-shield-person-fill fs-1 mb-2" style="color:#7c3aed;"></i>
                <div class="fs-2 fw-bold" style="color:#7c3aed;">${totalUtilisateurs}</div>
                <div class="text-muted small">Utilisateurs</div>
            </div>
        </a>
    </div>
    </sec:authorize>
</div>

<%-- Accès rapide selon le rôle --%>
<div class="row g-4">
    <sec:authorize access="hasAnyRole('RESPONSABLE','ENSEIGNANT')">
    <div class="col-md-6 col-xl-4">
        <div class="card h-100 p-4">
            <h5 class="fw-bold mb-3"><i class="bi bi-pencil-square me-2 text-warning"></i>Saisir une note</h5>
            <p class="text-muted small">Enregistrez une nouvelle note pour un étudiant.</p>
            <a href="${pageContext.request.contextPath}/notes/nouveau" class="btn btn-warning btn-sm">
                <i class="bi bi-plus-lg me-1"></i>Nouvelle note
            </a>
        </div>
    </div>
    </sec:authorize>
    <sec:authorize access="hasRole('RESPONSABLE')">
    <div class="col-md-6 col-xl-4">
        <div class="card h-100 p-4">
            <h5 class="fw-bold mb-3"><i class="bi bi-check2-circle me-2 text-success"></i>Valider les notes</h5>
            <p class="text-muted small">Il y a <strong>${notesEnCours}</strong> note(s) en attente de validation.</p>
            <a href="${pageContext.request.contextPath}/notes" class="btn btn-success btn-sm">
                <i class="bi bi-list-check me-1"></i>Voir les notes
            </a>
        </div>
    </div>
    <div class="col-md-6 col-xl-4">
        <div class="card h-100 p-4">
            <h5 class="fw-bold mb-3"><i class="bi bi-clock-history me-2 text-secondary"></i>Historique</h5>
            <p class="text-muted small">Consultez toutes les opérations effectuées.</p>
            <a href="${pageContext.request.contextPath}/historique" class="btn btn-secondary btn-sm">
                <i class="bi bi-eye me-1"></i>Voir l'historique
            </a>
        </div>
    </div>
    </sec:authorize>
    <sec:authorize access="hasRole('ETUDIANT')">
    <div class="col-md-6 col-xl-4">
        <div class="card h-100 p-4">
            <h5 class="fw-bold mb-3"><i class="bi bi-star me-2 text-warning"></i>Mes notes</h5>
            <p class="text-muted small">Consultez vos notes et votre moyenne.</p>
            <a href="${pageContext.request.contextPath}/notes/mes-notes" class="btn btn-warning btn-sm">
                <i class="bi bi-eye me-1"></i>Voir mes notes
            </a>
        </div>
    </div>
    </sec:authorize>
</div>

<%@ include file="layout/footer.jsp" %>
