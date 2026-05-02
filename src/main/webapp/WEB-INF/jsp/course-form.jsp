<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${formTitle}</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="page-shell narrow">
    <div class="hero-card compact">
        <div>
            <p class="eyebrow">Course Form</p>
            <h1>${formTitle}</h1>
            <p class="hero-copy">Add or update course information that students can later enroll in.</p>
        </div>
        <div class="hero-actions">
            <a class="button secondary" href="${pageContext.request.contextPath}/courses">Back to Courses</a>
        </div>
    </div>

    <c:if test="${not empty errorMessage}">
        <div class="alert error">${errorMessage}</div>
    </c:if>

    <c:if test="${not empty validationErrors}">
        <div class="alert error">${validationErrors}</div>
    </c:if>

    <form class="form-card" action="${pageContext.request.contextPath}${submitAction}" method="post">
        <input type="hidden" name="id" value="${course.id}">

        <label for="title">Course Title</label>
        <input id="title" type="text" name="title" value="${course.title}" placeholder="Enter course title">

        <label for="courseCode">Course Code</label>
        <input id="courseCode" type="text" name="courseCode" value="${course.courseCode}" placeholder="Enter course code">

        <label for="instructor">Instructor</label>
        <input id="instructor" type="text" name="instructor" value="${course.instructor}" placeholder="Enter instructor name">

        <label for="durationWeeks">Duration in Weeks</label>
        <input id="durationWeeks" type="number" min="1" name="durationWeeks" value="${course.durationWeeks}" placeholder="Enter duration">

        <div class="form-actions">
            <button class="button primary" type="submit">${submitLabel}</button>
        </div>
    </form>
</div>
</body>
</html>
