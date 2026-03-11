<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ include file="../layout/header.jsp" %>

<div class="d-flex justify-content-between align-items-center mb-4">
    <h2 class="fw-bold mb-0"><i class="bi bi-person-gear me-2"></i>${pageTitle}</h2>
    <a href="${pageContext.request.contextPath}/utilisateurs" class="btn btn-outline-secondary"><i class="bi bi-arrow-left me-1"></i>Retour</a>
</div>

<div class="card" style="max-width:600px;">
    <div class="card-header py-3 text-white fw-semibold" style="background:#7c3aed;">${action} un Utilisateur</div>
    <div class="card-body p-4">
        <c:set var="actionUrl" value="${utilisateur.id == null
            ? pageContext.request.contextPath.concat('/utilisateurs/nouveau')
            : pageContext.request.contextPath.concat('/utilisateurs/modifier/').concat(utilisateur.id)}"/>

        <form:form action="${actionUrl}" method="post" modelAttribute="utilisateur" novalidate="true">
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
                <div class="col-12">
                    <label class="form-label fw-semibold">Email <span class="text-danger">*</span></label>
                    <form:input path="email" type="email" cssClass="form-control"/>
                    <form:errors path="email" cssClass="text-danger small"/>
                </div>
                <div class="col-12">
                    <label class="form-label fw-semibold">Nom d'utilisateur <span class="text-danger">*</span></label>
                    <form:input path="username" cssClass="form-control"/>
                    <form:errors path="username" cssClass="text-danger small"/>
                </div>
                <div class="col-12">
                    <label class="form-label fw-semibold">
                        Mot de passe ${utilisateur.id != null ? '(laisser vide pour conserver)' : ''}
                        <c:if test="${utilisateur.id == null}"><span class="text-danger">*</span></c:if>
                    </label>
                    <form:password path="password" cssClass="form-control" placeholder="••••••••"/>
                    <form:errors path="password" cssClass="text-danger small"/>
                </div>
                <div class="col-12">
                    <label class="form-label fw-semibold">Rôle <span class="text-danger">*</span></label>
                    <form:select path="role" cssClass="form-select">
                        <form:option value="" label="-- Choisir --"/>
                        <c:forEach var="r" items="${roles}">
                            <form:option value="${r}">
                                <c:choose>
                                    <c:when test="${r == 'ROLE_RESPONSABLE'}">Responsable</c:when>
                                    <c:when test="${r == 'ROLE_ENSEIGNANT'}">Enseignant</c:when>
                                    <c:otherwise>Étudiant</c:otherwise>
                                </c:choose>
                            </form:option>
                        </c:forEach>
                    </form:select>
                    <form:errors path="role" cssClass="text-danger small"/>
                </div>
            </div>
            <div class="d-flex gap-2 mt-4">
                <button type="submit" class="btn text-white" style="background:#7c3aed;"><i class="bi bi-save me-1"></i>${action}</button>
                <a href="${pageContext.request.contextPath}/utilisateurs" class="btn btn-outline-secondary">Annuler</a>
            </div>
        </form:form>
    </div>
</div>
<%@ include file="../layout/footer.jsp" %>
