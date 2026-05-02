<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Students</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="page-shell">
    <div class="hero-card">
        <div>
            <p class="eyebrow">Student-Course Management System</p>
            <h1>Student Directory</h1>
            <p class="hero-copy">View, add, and update students while tracking the courses each student is enrolled in.</p>
        </div>
        <div class="hero-actions">
            <a class="button primary" href="${pageContext.request.contextPath}/students/new">Add Student</a>
            <a class="button secondary" href="${pageContext.request.contextPath}/courses">Manage Courses</a>
            <a class="button ghost" href="${pageContext.request.contextPath}/reports/student-courses">Join Report</a>
        </div>
    </div>

    <c:if test="${not empty successMessage}">
        <div class="alert success">${successMessage}</div>
    </c:if>

    <div class="table-card">
        <div class="section-heading">
            <h2>All Students</h2>
            <span class="pill">${students.size()} records</span>
        </div>

        <table>
            <thead>
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Enrollment No.</th>
                <th>Email</th>
                <th>Courses</th>
                <th>Action</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="student" items="${students}">
                <tr>
                    <td>${student.id}</td>
                    <td>${student.name}</td>
                    <td>${student.enrollmentNumber}</td>
                    <td>${student.email}</td>
                    <td>
                        <c:forEach var="course" items="${student.courses}" varStatus="status">
                            ${course.title}<c:if test="${not status.last}">, </c:if>
                        </c:forEach>
                    </td>
                    <td>
                        <a class="text-link" href="${pageContext.request.contextPath}/students/${student.id}/edit">Edit</a>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </div>
</div>
</body>
</html>
