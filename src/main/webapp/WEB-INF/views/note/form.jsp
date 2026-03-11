<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ include file="../layout/header.jsp" %>

<div class="d-flex justify-content-between align-items-center mb-4">
    <h2 class="fw-bold mb-0"><i class="bi bi-pencil-square me-2 text-warning"></i>${pageTitle}</h2>
    <a href="${pageContext.request.contextPath}/notes" class="btn btn-outline-secondary">
        <i class="bi bi-arrow-left me-1"></i>Retour
    </a>
</div>

<div class="card" style="max-width:600px;">
    <div class="card-header bg-warning py-3">
        <span class="fw-semibold text-dark">${action} une Note</span>
    </div>
    <div class="card-body p-4">
        <c:set var="actionUrl" value="${note.id == null
            ? pageContext.request.contextPath.concat('/notes/nouveau')
            : pageContext.request.contextPath.concat('/notes/modifier/').concat(note.id)}"/>

        <form:form action="${actionUrl}" method="post" modelAttribute="note" novalidate="true">
            <div class="mb-3">
                <label class="form-label fw-semibold">Étudiant <span class="text-danger">*</span></label>
                <form:select path="etudiant" cssClass="form-select">
                    <form:option value="" label="-- Sélectionner un étudiant --"/>
                    <form:options items="${etudiants}" itemValue="id" itemLabel="nom"/>
                </form:select>
                <form:errors path="etudiant" cssClass="text-danger small"/>
            </div>
            <div class="mb-3">
                <label class="form-label fw-semibold">Matière <span class="text-danger">*</span></label>
                <form:select path="matiere" cssClass="form-select">
                    <form:option value="" label="-- Sélectionner une matière --"/>
                    <form:options items="${matieres}" itemValue="id" itemLabel="nom"/>
                </form:select>
                <form:errors path="matiere" cssClass="text-danger small"/>
            </div>
            <div class="mb-3">
                <label class="form-label fw-semibold">Note /20 <span class="text-danger">*</span></label>
                <form:input path="valeur" type="number" cssClass="form-control"
                            placeholder="Ex: 14.5" min="0" max="20" step="0.5"/>
                <form:errors path="valeur" cssClass="text-danger small"/>
            </div>
            <div class="mb-3">
                <label class="form-label fw-semibold">Commentaire</label>
                <form:textarea path="commentaire" cssClass="form-control" rows="2"
                               placeholder="Remarque facultative..."/>
            </div>
            <div class="d-flex gap-2 mt-3">
                <button type="submit" class="btn btn-warning">
                    <i class="bi bi-save me-1"></i>${action}
                </button>
                <a href="${pageContext.request.contextPath}/notes" class="btn btn-outline-secondary">
                    Annuler
                </a>
            </div>
        </form:form>
    </div>
</div>
<%@ include file="../layout/footer.jsp" %>
