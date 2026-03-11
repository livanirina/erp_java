<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${pageTitle} — GestionÉcole</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css" rel="stylesheet">
    <style>
        body { background: #f0f4f8; }
        .sidebar {
            min-height: 100vh; width: 240px; min-width: 240px;
            background: linear-gradient(160deg, #1a3c5e 0%, #2563a8 100%);
        }
        .sidebar .nav-link { color: rgba(255,255,255,.80); border-radius: 8px; margin: 2px 0; transition: all .2s; }
        .sidebar .nav-link:hover, .sidebar .nav-link.active { background: rgba(255,255,255,.18); color: #fff; }
        .sidebar-section { color: rgba(255,255,255,.45); font-size: .68rem; text-transform: uppercase;
            font-weight: 700; letter-spacing: .06em; padding: .6rem 1rem .3rem; margin-top: .5rem; }
        .card { border: none; border-radius: 12px; box-shadow: 0 2px 12px rgba(0,0,0,.07); }
        .card-header { border-radius: 12px 12px 0 0 !important; }
        .badge-role-RESPONSABLE { background: #7c3aed; }
        .badge-role-ENSEIGNANT   { background: #0891b2; }
        .badge-role-ETUDIANT     { background: #059669; }
        .statut-EN_COURS  { background: #f59e0b; color: #fff; }
        .statut-VALIDE    { background: #10b981; color: #fff; }
        .statut-ANNULE    { background: #ef4444; color: #fff; }
    </style>
</head>
<body>
<div class="d-flex">

<!-- ═══ Sidebar ═════════════════════════════════════════════════ -->
<nav class="sidebar d-flex flex-column p-3">
    <div style="border-bottom:1px solid rgba(255,255,255,.15); padding-bottom:1rem; margin-bottom:.5rem;">
        <div class="text-white fw-bold fs-5"><i class="bi bi-mortarboard-fill me-2"></i>GestionÉcole</div>
        <sec:authentication property="name" var="currentUser"/>
        <div class="text-white-50 small mt-1">
            <i class="bi bi-person-circle me-1"></i>${currentUser}
            <sec:authorize access="hasRole('RESPONSABLE')"><span class="badge ms-1" style="background:#7c3aed;font-size:.65rem;">Responsable</span></sec:authorize>
            <sec:authorize access="hasRole('ENSEIGNANT')"><span class="badge ms-1" style="background:#0891b2;font-size:.65rem;">Enseignant</span></sec:authorize>
            <sec:authorize access="hasRole('ETUDIANT')"><span class="badge ms-1" style="background:#059669;font-size:.65rem;">Étudiant</span></sec:authorize>
        </div>
    </div>

    <ul class="nav flex-column gap-1 flex-grow-1">
        <li><a class="nav-link ${pageTitle == 'Tableau de Bord' ? 'active' : ''}"
               href="${pageContext.request.contextPath}/">
            <i class="bi bi-house-door me-2"></i>Accueil</a></li>

        <%-- GESTION (RESPONSABLE + ENSEIGNANT) --%>
        <sec:authorize access="hasAnyRole('RESPONSABLE','ENSEIGNANT')">
            <div class="sidebar-section">Gestion</div>

            <sec:authorize access="hasRole('RESPONSABLE')">
            <li><a class="nav-link ${pageTitle.contains('Filière') ? 'active' : ''}"
                   href="${pageContext.request.contextPath}/filieres">
                <i class="bi bi-diagram-3 me-2"></i>Filières</a></li>
            </sec:authorize>

            <li><a class="nav-link ${pageTitle.contains('Étudiant') ? 'active' : ''}"
                   href="${pageContext.request.contextPath}/etudiants">
                <i class="bi bi-people me-2"></i>Étudiants</a></li>

            <li><a class="nav-link ${pageTitle.contains('Matière') ? 'active' : ''}"
                   href="${pageContext.request.contextPath}/matieres">
                <i class="bi bi-book me-2"></i>Matières</a></li>
        </sec:authorize>

        <%-- NOTES --%>
        <div class="sidebar-section">Notes</div>
        <sec:authorize access="hasAnyRole('RESPONSABLE','ENSEIGNANT')">
            <li><a class="nav-link ${pageTitle == 'Liste des Notes' ? 'active' : ''}"
                   href="${pageContext.request.contextPath}/notes">
                <i class="bi bi-journal-text me-2"></i>Toutes les notes</a></li>
            <li><a class="nav-link ${pageTitle == 'Ajouter une Note' ? 'active' : ''}"
                   href="${pageContext.request.contextPath}/notes/nouveau">
                <i class="bi bi-plus-circle me-2"></i>Saisir une note</a></li>
        </sec:authorize>
        <sec:authorize access="hasRole('ETUDIANT')">
            <li><a class="nav-link ${pageTitle == 'Mes Notes' ? 'active' : ''}"
                   href="${pageContext.request.contextPath}/notes/mes-notes">
                <i class="bi bi-star me-2"></i>Mes notes</a></li>
        </sec:authorize>

        <%-- ADMINISTRATION (RESPONSABLE uniquement) --%>
        <sec:authorize access="hasRole('RESPONSABLE')">
            <div class="sidebar-section">Administration</div>
            <li><a class="nav-link ${pageTitle.contains('Utilisateur') ? 'active' : ''}"
                   href="${pageContext.request.contextPath}/utilisateurs">
                <i class="bi bi-people-fill me-2"></i>Utilisateurs</a></li>
            <li><a class="nav-link ${pageTitle.contains('Historique') ? 'active' : ''}"
                   href="${pageContext.request.contextPath}/historique">
                <i class="bi bi-clock-history me-2"></i>Historique</a></li>
        </sec:authorize>
    </ul>

    <%-- Déconnexion --%>
    <a href="${pageContext.request.contextPath}/auth/logout"
       class="btn btn-outline-light btn-sm w-100 mt-2">
        <i class="bi bi-box-arrow-right me-1"></i>Déconnexion
    </a>
</nav>

<!-- ═══ Contenu principal ═══════════════════════════════════════ -->
<main class="flex-grow-1 p-4" style="min-height:100vh;">
    <c:if test="${not empty successMessage}">
        <div class="alert alert-success alert-dismissible fade show">
            <i class="bi bi-check-circle-fill me-2"></i>${successMessage}
            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
        </div>
    </c:if>
    <c:if test="${not empty errorMessage}">
        <div class="alert alert-danger alert-dismissible fade show">
            <i class="bi bi-exclamation-circle-fill me-2"></i>${errorMessage}
            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
        </div>
    </c:if>
