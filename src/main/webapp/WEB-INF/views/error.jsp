<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="layout/header.jsp" %>
<div class="text-center py-5">
    <i class="bi bi-exclamation-triangle-fill text-danger" style="font-size:4rem;"></i>
    <h2 class="fw-bold mt-3">${pageTitle}</h2>
    <p class="text-muted">${errorMessage}</p>
    <a href="${pageContext.request.contextPath}/" class="btn btn-primary"><i class="bi bi-house me-1"></i>Retour à l'accueil</a>
</div>
<%@ include file="layout/footer.jsp" %>
