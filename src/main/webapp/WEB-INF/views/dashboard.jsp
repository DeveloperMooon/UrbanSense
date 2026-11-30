<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.urbansense.model.Complaint" %>
<%!
    private String esc(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
                .replace("\"", "&quot;").replace("'", "&#39;");
    }
%>
<%
    List<Complaint> complaints = (List<Complaint>) request.getAttribute("complaints");
    if (complaints == null) complaints = java.util.Collections.emptyList();
%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>UrbanSense | Complaint Dashboard</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  <link href="<%= request.getContextPath() %>/assets/css/style.css" rel="stylesheet">
</head>
<body>
<nav class="navbar navbar-expand-lg navbar-dark urban-navbar">
  <div class="container"><a class="navbar-brand fw-bold" href="<%= request.getContextPath() %>/complaints">UrbanSense</a>
  <span class="navbar-text text-white">Smart City Management System</span></div>
</nav>
<main class="container py-4 py-lg-5">
  <section class="hero p-4 p-lg-5 mb-4">
    <div class="row align-items-center g-3">
      <div class="col-lg-8">
        <span class="eyebrow">SMARTER CITIES START HERE</span>
        <h1 class="display-6 fw-bold mt-2">City Complaint Dashboard</h1>
        <p class="lead mb-0">Report civic issues, keep records organized, and track complaint status.</p>
      </div>
      <div class="col-lg-4 text-lg-end"><span class="stat-pill"><%= complaints.size() %> complaint(s)</span></div>
    </div>
  </section>

  <div class="row g-4">
    <section class="col-lg-4">
      <div class="panel h-100">
        <h2 class="h4 mb-3">Register a complaint</h2>
        <form method="post" action="<%= request.getContextPath() %>/complaints">
          <input type="hidden" name="action" value="create">
          <input type="hidden" name="csrfToken" value="<%= esc((String) request.getAttribute("csrfToken")) %>">
          <div class="mb-3"><label class="form-label" for="title">Complaint title</label><input class="form-control" id="title" name="title" maxlength="120" required placeholder="e.g. Broken streetlight"></div>
          <div class="mb-3"><label class="form-label" for="category">Category</label>
            <select class="form-select" id="category" name="category" required>
              <option value="">Choose a category</option><option>Road Maintenance</option><option>Waste Management</option><option>Streetlight</option><option>Water Supply</option><option>Drainage</option><option>Other</option>
            </select>
          </div>
          <div class="mb-3"><label class="form-label" for="location">Location</label><input class="form-control" id="location" name="location" maxlength="180" required placeholder="Sector / street / area"></div>
          <div class="mb-3"><label class="form-label" for="description">Description</label><textarea class="form-control" id="description" name="description" rows="4" maxlength="4000" required placeholder="Describe the issue..."></textarea></div>
          <button class="btn btn-urban w-100" type="submit">Submit complaint</button>
        </form>
      </div>
    </section>

    <section class="col-lg-8">
      <div class="panel">
        <div class="d-flex flex-wrap justify-content-between align-items-center gap-2 mb-3">
          <div><h2 class="h4 mb-1">Recent complaints</h2><p class="text-secondary mb-0 small">Records are loaded from the MySQL database.</p></div>
          <a class="btn btn-outline-secondary btn-sm" href="<%= request.getContextPath() %>/complaints">Refresh</a>
        </div>
        <% if (complaints.isEmpty()) { %>
          <div class="empty-state"><div class="empty-icon">✓</div><h3 class="h5">No complaints yet</h3><p class="mb-0 text-secondary">Submit the first complaint using the form.</p></div>
        <% } else { %>
          <div class="table-responsive">
            <table class="table align-middle">
              <thead><tr><th>ID / Title</th><th>Category &amp; Location</th><th>Status</th><th>Update</th></tr></thead>
              <tbody>
              <% for (Complaint c : complaints) { String statusClass = "Resolved".equals(c.getStatus()) ? "resolved" : ("In Progress".equals(c.getStatus()) ? "progress" : "pending"); %>
                <tr>
                  <td><span class="text-secondary small">#<%= c.getId() %></span><div class="fw-semibold"><%= esc(c.getTitle()) %></div><div class="small text-secondary"><%= esc(c.getDescription()) %></div></td>
                  <td><div><%= esc(c.getCategory()) %></div><div class="small text-secondary"><%= esc(c.getLocation()) %></div></td>
                  <td><span class="status <%= statusClass %>"><%= esc(c.getStatus()) %></span></td>
                  <td><form method="post" action="<%= request.getContextPath() %>/complaints" class="d-flex gap-1">
                    <input type="hidden" name="action" value="status"><input type="hidden" name="id" value="<%= c.getId() %>"><input type="hidden" name="csrfToken" value="<%= esc((String) request.getAttribute("csrfToken")) %>">
                    <select class="form-select form-select-sm" name="status" aria-label="New status">
                      <option <%= "Pending".equals(c.getStatus()) ? "selected" : "" %>>Pending</option>
                      <option <%= "In Progress".equals(c.getStatus()) ? "selected" : "" %>>In Progress</option>
                      <option <%= "Resolved".equals(c.getStatus()) ? "selected" : "" %>>Resolved</option>
                    </select><button class="btn btn-sm btn-outline-primary" type="submit">Save</button>
                  </form></td>
                </tr>
              <% } %>
              </tbody>
            </table>
          </div>
        <% } %>
      </div>
    </section>
  </div>
  <footer class="text-center text-secondary small mt-4">UrbanSense · Java · Jakarta Servlets · JDBC · MySQL</footer>
</main>
</body>
</html>
