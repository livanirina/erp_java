<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Inscription — GestionÉcole</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css" rel="stylesheet">
    <style>
        body { background: linear-gradient(135deg, #1a3c5e 0%, #2563a8 100%); min-height: 100vh; }
        .card { border-radius: 18px; border: none; box-shadow: 0 8px 40px rgba(0,0,0,0.25); }
    </style>
</head>
<body class="d-flex align-items-center justify-content-center py-4">
<div class="container" style="max-width:520px;">
    <div class="card p-4">
        <div class="text-center mb-4">
            <i class="bi bi-person-plus-fill" style="font-size:2.5rem;color:#2563a8;"></i>
            <h3 class="fw-bold mt-2 mb-0">Créer un compte</h3>
            <p class="text-muted small">Remplissez les informations ci-dessous</p>
        </div>

        <c:if test="${not empty errorMessage}">
            <div class="alert alert-danger py-2">${errorMessage}</div>
        </c:if>

        <form:form action="${pageContext.request.contextPath}/auth/register"
                   method="post" modelAttribute="utilisateur" novalidate="true">

            <div class="row g-3">
                <div class="col-md-6">
                    <label class="form-label fw-semibold">Nom <span class="text-danger">*</span></label>
                    <form:input path="nom" cssClass="form-control" placeholder="DUPONT"/>
                    <form:errors path="nom" cssClass="text-danger small"/>
                </div>
                <div class="col-md-6">
                    <label class="form-label fw-semibold">Prénom <span class="text-danger">*</span></label>
                    <form:input path="prenom" cssClass="form-control" placeholder="Jean"/>
                    <form:errors path="prenom" cssClass="text-danger small"/>
                </div>
                <div class="col-12">
                    <label class="form-label fw-semibold">Email <span class="text-danger">*</span></label>
                    <form:input path="email" type="email" cssClass="form-control" placeholder="jean@ecole.ma"/>
                    <form:errors path="email" cssClass="text-danger small"/>
                </div>
                <div class="col-12">
                    <label class="form-label fw-semibold">Nom d'utilisateur <span class="text-danger">*</span></label>
                    <form:input path="username" cssClass="form-control" placeholder="jean.dupont"/>
                    <form:errors path="username" cssClass="text-danger small"/>
                </div>
                <div class="col-12">
                    <label class="form-label fw-semibold">Mot de passe <span class="text-danger">*</span></label>
                    <form:password path="password" cssClass="form-control" placeholder="••••••••"/>
                    <form:errors path="password" cssClass="text-danger small"/>
                </div>
                <div class="col-12">
                    <label class="form-label fw-semibold">Rôle <span class="text-danger">*</span></label>
                    <form:select path="role" cssClass="form-select">
                        <form:option value="" label="-- Choisir un rôle --"/>
                        <c:forEach var="r" items="${roles}">
                            <form:option value="${r}">
                                <c:choose>
                                    <c:when test="${r == 'ROLE_ENSEIGNANT'}">Enseignant</c:when>
                                    <c:when test="${r == 'ROLE_ETUDIANT'}">Étudiant</c:when>
                                    <c:otherwise>${r}</c:otherwise>
                                </c:choose>
                            </form:option>
                        </c:forEach>
                    </form:select>
                    <form:errors path="role" cssClass="text-danger small"/>
                </div>
            </div>

            <button type="submit" class="btn btn-primary w-100 py-2 fw-semibold mt-4">
                <i class="bi bi-person-check me-1"></i>Créer mon compte
            </button>
        </form:form>

        <hr class="my-3">
        <p class="text-center mb-0 text-muted small">
            Déjà inscrit ?
            <a href="${pageContext.request.contextPath}/auth/login" class="fw-semibold">Se connecter</a>
        </p>
    </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
