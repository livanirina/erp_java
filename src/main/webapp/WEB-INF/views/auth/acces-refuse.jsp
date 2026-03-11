<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8"><title>Accès Refusé</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css" rel="stylesheet">
    <style>body{background:#f0f4f8;}</style>
</head>
<body class="d-flex align-items-center justify-content-center min-vh-100">
<div class="text-center">
    <i class="bi bi-shield-lock-fill text-danger" style="font-size:5rem;"></i>
    <h1 class="fw-bold mt-3">Accès refusé</h1>
    <p class="text-muted">Vous n'avez pas les permissions nécessaires pour accéder à cette page.</p>
    <a href="${pageContext.request.contextPath}/" class="btn btn-primary">
        <i class="bi bi-house me-1"></i>Retour à l'accueil
    </a>
</div>
</body>
</html>
