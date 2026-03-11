<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ include file="../layout/header.jsp" %>
<div class="d-flex justify-content-between align-items-center mb-4">
    <h2 class="fw-bold mb-0"><i class="bi bi-diagram-3 me-2 text-success"></i>${pageTitle}</h2>
    <a href="${pageContext.request.contextPath}/filieres" class="btn btn-outline-secondary"><i class="bi bi-arrow-left me-1"></i>Retour</a>
</div>
<div class="card" style="max-width:500px;">
    <div class="card-header bg-success text-white py-3 fw-semibold">${action} une Filière</div>
    <div class="card-body p-4">
        <c:set var="actionUrl" value="${filiere.id == null
            ? pageContext.request.contextPath.concat('/filieres/nouveau')
            : pageContext.request.contextPath.concat('/filieres/modifier/').concat(filiere.id)}"/>
        <form:form action="${actionUrl}" method="post" modelAttribute="filiere" novalidate="true">
            <div class="mb-3">
                <label class="form-label fw-semibold">Nom <span class="text-danger">*</span></label>
                <form:input path="nom" cssClass="form-control" placeholder="Ex: Informatique"/>
                <form:errors path="nom" cssClass="text-danger small"/>
            </div>
            <div class="mb-3">
                <label class="form-label fw-semibold">Code</label>
                <form:input path="code" cssClass="form-control" placeholder="Ex: INFO"/>
            </div>
            <div class="mb-3">
                <label class="form-label fw-semibold">Description</label>
                <form:textarea path="description" cssClass="form-control" rows="2"/>
            </div>
            <div class="d-flex gap-2">
                <button type="submit" class="btn btn-success"><i class="bi bi-save me-1"></i>${action}</button>
                <a href="${pageContext.request.contextPath}/filieres" class="btn btn-outline-secondary">Annuler</a>
            </div>
        </form:form>
    </div>
</div>
<%@ include file="../layout/footer.jsp" %>
