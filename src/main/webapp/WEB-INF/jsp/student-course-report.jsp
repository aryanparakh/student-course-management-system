<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Student-Course Join Report</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="page-shell">
    <div class="hero-card">
        <div>
            <p class="eyebrow">Custom Repository Query</p>
            <h1>Student-Course Join Report</h1>
            <p class="hero-copy">This report is generated from a JPQL inner join between the Student and Course entities.</p>
        </div>
        <div class="hero-actions">
            <a class="button secondary" href="${pageContext.request.contextPath}/students">Students</a>
            <a class="button ghost" href="${pageContext.request.contextPath}/courses">Courses</a>
        </div>
    </div>

    <div class="table-card">
        <div class="section-heading">
            <h2>Joined Data</h2>
            <span class="pill">${reportRows.size()} rows</span>
        </div>

        <table>
            <thead>
            <tr>
                <th>Student Name</th>
                <th>Enrollment No.</th>
                <th>Course Title</th>
                <th>Course Code</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="row" items="${reportRows}">
                <tr>
                    <td>${row.studentName}</td>
                    <td>${row.enrollmentNumber}</td>
                    <td>${row.courseTitle}</td>
                    <td>${row.courseCode}</td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </div>
</div>
</body>
</html>
