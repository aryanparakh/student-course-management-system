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
            <p class="eyebrow">Student Form</p>
            <h1>${formTitle}</h1>
            <p class="hero-copy">Capture student details and map the student to one or more courses.</p>
        </div>
        <div class="hero-actions">
            <a class="button secondary" href="${pageContext.request.contextPath}/students">Back to Students</a>
        </div>
    </div>

    <c:if test="${not empty errorMessage}">
        <div class="alert error">${errorMessage}</div>
    </c:if>

    <form class="form-card" action="${pageContext.request.contextPath}${submitAction}" method="post">
        <input type="hidden" name="id" value="${student.id}">

        <label for="name">Student Name</label>
        <input id="name" type="text" name="name" value="${student.name}" placeholder="Enter student name">

        <label for="enrollmentNumber">Enrollment Number</label>
        <input id="enrollmentNumber" type="text" name="enrollmentNumber" value="${student.enrollmentNumber}" placeholder="Enter enrollment number">

        <label for="email">Email Address</label>
        <input id="email" type="email" name="email" value="${student.email}" placeholder="Enter email address">

        <label for="courseIds">Assign Courses</label>
        <select id="courseIds" name="courseIds" multiple>
            <c:forEach var="course" items="${courses}">
                <option value="${course.id}"
                    <c:forEach var="selectedId" items="${selectedCourseIds}">
                        <c:if test="${selectedId == course.id}">selected</c:if>
                    </c:forEach>
                >${course.title} (${course.courseCode})</option>
            </c:forEach>
        </select>

        <p class="hint">Hold Ctrl while clicking to select multiple courses.</p>

        <c:if test="${not empty validationErrors}">
            <div class="alert error">${validationErrors}</div>
        </c:if>

        <div class="form-actions">
            <button class="button primary" type="submit">${submitLabel}</button>
            <a class="button ghost" href="${pageContext.request.contextPath}/courses/new">Need a new course first?</a>
        </div>
    </form>
</div>
</body>
</html>
