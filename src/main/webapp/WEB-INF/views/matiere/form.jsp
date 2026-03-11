<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ include file="../layout/header.jsp" %>

<div class="d-flex justify-content-between align-items-center mb-4">
    <h2 class="fw-bold mb-0"><i class="bi bi-book me-2 text-info"></i>${pageTitle}</h2>
    <a href="${pageContext.request.contextPath}/matieres" class="btn btn-outline-secondary"><i class="bi bi-arrow-left me-1"></i>Retour</a>
</div>

<div class="card" style="max-width:600px;">
    <div class="card-header bg-info text-white py-3"><span class="fw-semibold">${action} une Matière</span></div>
    <div class="card-body p-4">
        <c:set var="actionUrl" value="${matiere.id == null
            ? pageContext.request.contextPath.concat('/matieres/nouveau')
            : pageContext.request.contextPath.concat('/matieres/modifier/').concat(matiere.id)}"/>

        <form:form action="${actionUrl}" method="post" modelAttribute="matiere" novalidate="true">
            <div class="mb-3">
                <label class="form-label fw-semibold">Nom <span class="text-danger">*</span></label>
                <form:input path="nom" cssClass="form-control" placeholder="Ex: Mathématiques"/>
                <form:errors path="nom" cssClass="text-danger small"/>
            </div>
            <div class="row g-3 mb-3">
                <div class="col-md-6">
                    <label class="form-label fw-semibold">Code</label>
                    <form:input path="code" cssClass="form-control" placeholder="Ex: MATH"/>
                    <form:errors path="code" cssClass="text-danger small"/>
                </div>
                <div class="col-md-6">
                    <label class="form-label fw-semibold">Coefficient <span class="text-danger">*</span></label>
                    <form:input path="coefficient" type="number" cssClass="form-control" step="0.5" min="0.5" max="10"/>
                    <form:errors path="coefficient" cssClass="text-danger small"/>
                </div>
            </div>
            <div class="mb-3">
                <label class="form-label fw-semibold">Enseignant responsable</label>
                <form:select path="enseignant" cssClass="form-select">
                    <form:option value="" label="-- Aucun --"/>
                    <form:options items="${enseignants}" itemValue="id" itemLabel="username"/>
                </form:select>
            </div>
            <div class="mb-3">
                <label class="form-label fw-semibold">Description</label>
                <form:textarea path="description" cssClass="form-control" rows="2"/>
            </div>
            <div class="d-flex gap-2">
                <button type="submit" class="btn btn-info text-white"><i class="bi bi-save me-1"></i>${action}</button>
                <a href="${pageContext.request.contextPath}/matieres" class="btn btn-outline-secondary">Annuler</a>
            </div>
        </form:form>
    </div>
</div>
<%@ include file="../layout/footer.jsp" %>
