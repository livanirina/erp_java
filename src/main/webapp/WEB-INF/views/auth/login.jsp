<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Connexion — GestionÉcole</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css" rel="stylesheet">
    <style>
        body { background: linear-gradient(135deg, #1a3c5e 0%, #2563a8 100%); min-height: 100vh; }
        .login-card { border-radius: 18px; border: none; box-shadow: 0 8px 40px rgba(0,0,0,0.25); }
        .brand-icon { font-size: 3rem; color: #2563a8; }
    </style>
</head>
<body class="d-flex align-items-center justify-content-center">
<div class="container" style="max-width:420px;">
    <div class="card login-card p-4">
        <div class="text-center mb-4">
            <i class="bi bi-mortarboard-fill brand-icon"></i>
            <h3 class="fw-bold mt-2 mb-0">GestionÉcole</h3>
            <p class="text-muted small">Connectez-vous à votre espace</p>
        </div>

        <c:if test="${param.error != null}">
            <div class="alert alert-danger py-2">
                <i class="bi bi-exclamation-circle me-1"></i>Nom d'utilisateur ou mot de passe incorrect.
            </div>
        </c:if>
        <c:if test="${param.logout != null}">
            <div class="alert alert-success py-2">
                <i class="bi bi-check-circle me-1"></i>Déconnexion réussie.
            </div>
        </c:if>
        <c:if test="${param.registered != null}">
            <div class="alert alert-success py-2">
                <i class="bi bi-check-circle me-1"></i>Inscription réussie ! Connectez-vous.
            </div>
        </c:if>

        <form action="${pageContext.request.contextPath}/auth/login" method="post">

            <div class="mb-3">
                <label class="form-label fw-semibold">Nom d'utilisateur</label>
                <div class="input-group">
                    <span class="input-group-text"><i class="bi bi-person"></i></span>
                    <input type="text" name="username" class="form-control"
                           placeholder="admin" required autofocus>
                </div>
            </div>

            <div class="mb-4">
                <label class="form-label fw-semibold">Mot de passe</label>
                <div class="input-group">
                    <span class="input-group-text"><i class="bi bi-lock"></i></span>
                    <input type="password" name="password" class="form-control"
                           placeholder="••••••••" required>
                </div>
            </div>

            <button type="submit" class="btn btn-primary w-100 py-2 fw-semibold">
                <i class="bi bi-box-arrow-in-right me-1"></i>Se connecter
            </button>
        </form>

        <hr class="my-3">
        <p class="text-center mb-0 text-muted small">
            Pas encore de compte ?
            <a href="${pageContext.request.contextPath}/auth/register" class="fw-semibold">S'inscrire</a>
        </p>
    </div>

    <p class="text-center text-white-50 small mt-3">
        Compte par défaut : <strong class="text-white">admin</strong> / <strong class="text-white">admin123</strong>
    </p>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
