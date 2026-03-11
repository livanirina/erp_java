<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ include file="../layout/header.jsp" %>

<div class="d-flex justify-content-between align-items-center mb-4">
    <h2 class="fw-bold mb-0"><i class="bi bi-person-plus me-2 text-primary"></i>${pageTitle}</h2>
    <a href="${pageContext.request.contextPath}/etudiants" class="btn btn-outline-secondary"><i class="bi bi-arrow-left me-1"></i>Retour</a>
</div>
<div class="card" style="max-width:700px;">
    <div class="card-header bg-primary text-white py-3 fw-semibold">${action} un Étudiant</div>
    <div class="card-body p-4">
        <c:set var="actionUrl" value="${etudiant.id == null
            ? pageContext.request.contextPath.concat('/etudiants/nouveau')
            : pageContext.request.contextPath.concat('/etudiants/modifier/').concat(etudiant.id)}"/>

        <form:form action="${actionUrl}" method="post" modelAttribute="etudiant" novalidate="true">
            <div class="row g-3">
                <div class="col-md-6">
                    <label class="form-label fw-semibold">Nom <span class="text-danger">*</span></label>
                    <form:input path="nom" cssClass="form-control"/>
                    <form:errors path="nom" cssClass="text-danger small"/>
                </div>
                <div class="col-md-6">
                    <label class="form-label fw-semibold">Prénom <span class="text-danger">*</span></label>
                    <form:input path="prenom" cssClass="form-control"/>
                    <form:errors path="prenom" cssClass="text-danger small"/>
                </div>
                <div class="col-md-6">
                    <label class="form-label fw-semibold">Email <span class="text-danger">*</span></label>
                    <form:input path="email" type="email" cssClass="form-control"/>
                    <form:errors path="email" cssClass="text-danger small"/>
                </div>
                <div class="col-md-6">
                    <label class="form-label fw-semibold">Téléphone</label>
                    <form:input path="telephone" cssClass="form-control" placeholder="0612345678"/>
                    <form:errors path="telephone" cssClass="text-danger small"/>
                </div>
                <div class="col-md-6">
                    <label class="form-label fw-semibold">Date de naissance</label>
                    <form:input path="dateNaissance" type="date" cssClass="form-control"/>
                    <form:errors path="dateNaissance" cssClass="text-danger small"/>
                </div>
                <div class="col-md-6">
                    <label class="form-label fw-semibold">Filière</label>
                    <form:select path="filiere" cssClass="form-select">
                        <form:option value="" label="-- Aucune --"/>
                        <form:options items="${filieres}" itemValue="id" itemLabel="nom"/>
                    </form:select>
                </div>
            </div>
            <div class="d-flex gap-2 mt-4">
                <button type="submit" class="btn btn-primary"><i class="bi bi-save me-1"></i>${action}</button>
                <a href="${pageContext.request.contextPath}/etudiants" class="btn btn-outline-secondary">Annuler</a>
            </div>
        </form:form>
    </div>
</div>
<%@ include file="../layout/footer.jsp" %>
