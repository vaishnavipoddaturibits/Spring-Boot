<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${pageTitle}</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background: #f0f2f5; color: #333; }
        header { background: linear-gradient(135deg, #1a237e, #283593); color: white; padding: 18px 40px; display: flex; align-items: center; justify-content: space-between; box-shadow: 0 2px 8px rgba(0,0,0,0.3); }
        header h1 { font-size: 1.6rem; letter-spacing: 1px; }
        nav { background: #283593; display: flex; gap: 4px; padding: 0 40px; }
        nav a { color: rgba(255,255,255,0.8); text-decoration: none; padding: 12px 20px; font-size: 0.9rem; font-weight: 600; transition: background 0.2s, color 0.2s; border-bottom: 3px solid transparent; }
        nav a:hover { color: white; background: rgba(255,255,255,0.1); }
        .container { max-width: 600px; margin: 40px auto; padding: 0 20px; }
        .form-card { background: white; border-radius: 10px; box-shadow: 0 4px 15px rgba(0,0,0,0.05); padding: 30px 40px; }
        .form-card h2 { color: #1a237e; margin-bottom: 25px; font-size: 1.5rem; text-align: center; }
        .form-group { margin-bottom: 20px; }
        .form-group label { display: block; font-weight: 600; margin-bottom: 8px; color: #444; font-size: 0.95rem; }
        .form-control { width: 100%; padding: 12px 15px; border: 1px solid #ccc; border-radius: 6px; font-size: 1rem; transition: border-color 0.2s; }
        .form-control:focus { outline: none; border-color: #1a237e; box-shadow: 0 0 0 3px rgba(26,35,126,0.1); }
        .form-actions { display: flex; justify-content: space-between; align-items: center; margin-top: 30px; }
        .btn-submit { background: #2e7d32; color: white; border: none; padding: 12px 25px; border-radius: 6px; font-size: 1rem; font-weight: 600; cursor: pointer; transition: background 0.2s; flex-grow: 1; margin-right: 15px; }
        .btn-submit:hover { background: #1b5e20; }
        .btn-cancel { background: #e0e0e0; color: #333; text-decoration: none; padding: 12px 25px; border-radius: 6px; font-size: 1rem; font-weight: 600; transition: background 0.2s; text-align: center; }
        .btn-cancel:hover { background: #bdbdbd; }
        .alert-error { background: #ffebee; color: #c62828; border-left: 4px solid #ef5350; padding: 12px 18px; border-radius: 6px; margin-bottom: 20px; font-size: 0.95rem; }
    </style>
</head>
<body>

<header>
    <h1>&#128218; Student & Course Management</h1>
</header>
<nav>
    <a href="/">&#8592; Back to Dashboard</a>
</nav>

<div class="container">
    <div class="form-card">
        <h2>${pageTitle}</h2>
        
        <% if (request.getAttribute("errorMessage") != null) { %>
            <div class="alert-error"><%= request.getAttribute("errorMessage") %></div>
        <% } %>

        <form action="${course.id == null ? '/add-course' : '/update-course/' += course.id}" method="post">
            <div class="form-group">
                <label>Course Title</label>
                <input type="text" name="title" class="form-control" value="${course.title}" required placeholder="Enter course title">
            </div>
            
            <div class="form-group">
                <label>Description</label>
                <input type="text" name="description" class="form-control" value="${course.description}" required placeholder="Enter description">
            </div>

            <div class="form-group">
                <label>Category</label>
                <select name="category" class="form-control" required>
                    <option value="" disabled ${course.category == null ? 'selected' : ''}>Select Category...</option>
                    <option value="Mathematics" ${course.category eq 'Mathematics' ? 'selected' : ''}>Mathematics</option>
                    <option value="Science" ${course.category eq 'Science' ? 'selected' : ''}>Science</option>
                    <option value="Computer Science" ${course.category eq 'Computer Science' ? 'selected' : ''}>Computer Science</option>
                    <option value="History" ${course.category eq 'History' ? 'selected' : ''}>History</option>
                    <option value="Arts" ${course.category eq 'Arts' ? 'selected' : ''}>Arts</option>
                    <option value="Health" ${course.category eq 'Health' ? 'selected' : ''}>Health</option>
                </select>
            </div>

            <div class="form-group">
                <label>Assign Student</label>
                <select name="studentId" class="form-control" required>
                    <option value="" disabled ${course.student == null ? 'selected' : ''}>Select Student...</option>
                    <c:forEach var="s" items="${students}">
                        <option value="${s.id}" ${course.student != null && course.student.id == s.id ? 'selected' : ''}>${s.name} (${s.email})</option>
                    </c:forEach>
                </select>
            </div>

            <div class="form-actions">
                <button type="submit" class="btn-submit">Save Course</button>
                <a href="/" class="btn-cancel">Cancel</a>
            </div>
        </form>
    </div>
</div>

</body>
</html>
