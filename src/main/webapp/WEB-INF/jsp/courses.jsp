<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Courses</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="page-shell">
    <div class="hero-card">
        <div>
            <p class="eyebrow">Course Administration</p>
            <h1>Course Catalog</h1>
            <p class="hero-copy">Maintain course details that can later be assigned to students from the student form.</p>
        </div>
        <div class="hero-actions">
            <a class="button primary" href="${pageContext.request.contextPath}/courses/new">Add Course</a>
            <a class="button secondary" href="${pageContext.request.contextPath}/students">Manage Students</a>
        </div>
    </div>

    <c:if test="${not empty successMessage}">
        <div class="alert success">${successMessage}</div>
    </c:if>

    <div class="table-card">
        <div class="section-heading">
            <h2>All Courses</h2>
            <span class="pill">${courses.size()} records</span>
        </div>

        <table>
            <thead>
            <tr>
                <th>ID</th>
                <th>Title</th>
                <th>Course Code</th>
                <th>Instructor</th>
                <th>Duration (Weeks)</th>
                <th>Action</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="course" items="${courses}">
                <tr>
                    <td>${course.id}</td>
                    <td>${course.title}</td>
                    <td>${course.courseCode}</td>
                    <td>${course.instructor}</td>
                    <td>${course.durationWeeks}</td>
                    <td>
                        <a class="text-link" href="${pageContext.request.contextPath}/courses/${course.id}/edit">Edit</a>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </div>
</div>
</body>
</html>
