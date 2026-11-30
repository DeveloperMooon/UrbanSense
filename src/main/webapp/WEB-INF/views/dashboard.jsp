<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.urbansense.model.Complaint" %>
<%!
    private String esc(String value) {
        if (value == null) return "";
        return value.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
                .replace("\"", "&quot;").replace("'", "&#39;");
    }
%>
<%
    List<Complaint> complaints = (List<Complaint>) request.getAttribute("complaints");
    if (complaints == null) complaints = java.util.Collections.emptyList();

    int pendingCount = 0;
    int inProgressCount = 0;
    int resolvedCount = 0;
    for (Complaint complaint : complaints) {
        if ("Resolved".equals(complaint.getStatus())) resolvedCount++;
        else if ("In Progress".equals(complaint.getStatus())) inProgressCount++;
        else if ("Pending".equals(complaint.getStatus())) pendingCount++;
    }
    String csrfToken = (String) request.getAttribute("csrfToken");
    String successMessage = (String) request.getAttribute("successMessage");
%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <meta name="description" content="UrbanSense smart city complaint management dashboard">
  <title>UrbanSense | City Complaint Dashboard</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  <link href="<%= request.getContextPath() %>/assets/css/style.css" rel="stylesheet">
</head>
<body>
<nav class="navbar navbar-expand urban-navbar" aria-label="Primary navigation">
  <div class="container">
    <a class="navbar-brand brand-lockup" href="<%= request.getContextPath() %>/complaints" aria-label="UrbanSense dashboard">
      <span class="brand-mark" aria-hidden="true">U</span>
      <span>UrbanSense</span>
    </a>
    <div class="navbar-status">
      <span class="live-dot" aria-hidden="true"></span>
      <span>City services dashboard</span>
    </div>
  </div>
</nav>

<main class="container dashboard-shell">
  <section class="hero dashboard-hero" aria-labelledby="dashboard-title">
    <div class="hero-copy">
      <span class="eyebrow">SMARTER CITIES, BETTER RESPONSES</span>
      <h1 id="dashboard-title">Complaint command center</h1>
      <p>Register civic issues, monitor resolution progress, and keep every report visible to your city team.</p>
    </div>
    <div class="hero-stat" aria-label="Total complaints">
      <span class="hero-stat-label">All reports</span>
      <strong><%= complaints.size() %></strong>
      <span>in the system</span>
    </div>
  </section>

  <% if (successMessage != null && !successMessage.isBlank()) { %>
    <div class="alert alert-success app-alert" role="status">
      <span class="alert-icon" aria-hidden="true">&#10003;</span>
      <span><%= esc(successMessage) %></span>
    </div>
  <% } %>

  <section class="summary-grid" aria-label="Complaint summary">
    <article class="metric-card total-card">
      <div class="metric-icon" aria-hidden="true">#</div>
      <div><span class="metric-label">Total complaints</span><strong><%= complaints.size() %></strong><small>All submitted reports</small></div>
    </article>
    <article class="metric-card pending-card">
      <div class="metric-icon" aria-hidden="true">!</div>
      <div><span class="metric-label">Pending</span><strong><%= pendingCount %></strong><small>Awaiting action</small></div>
    </article>
    <article class="metric-card progress-card">
      <div class="metric-icon" aria-hidden="true">~</div>
      <div><span class="metric-label">In progress</span><strong><%= inProgressCount %></strong><small>Work underway</small></div>
    </article>
    <article class="metric-card resolved-card">
      <div class="metric-icon" aria-hidden="true">&#10003;</div>
      <div><span class="metric-label">Resolved</span><strong><%= resolvedCount %></strong><small>Completed reports</small></div>
    </article>
  </section>

  <div class="row g-4 align-items-start">
    <section class="col-xl-4 col-lg-5" aria-labelledby="register-title">
      <div class="panel form-panel">
        <div class="panel-heading">
          <div><span class="section-kicker">NEW REPORT</span><h2 id="register-title">Register a complaint</h2></div>
          <span class="heading-icon" aria-hidden="true">+</span>
        </div>
        <p class="panel-intro">Give the city team enough detail to investigate and respond quickly.</p>
        <form method="post" action="<%= request.getContextPath() %>/complaints">
          <input type="hidden" name="action" value="create">
          <input type="hidden" name="csrfToken" value="<%= esc(csrfToken) %>">
          <div class="mb-3">
            <label class="form-label" for="title">Complaint title</label>
            <input class="form-control" id="title" name="title" maxlength="120" required placeholder="e.g. Broken streetlight">
          </div>
          <div class="mb-3">
            <label class="form-label" for="category">Category</label>
            <select class="form-select" id="category" name="category" required>
              <option value="">Choose a category</option>
              <option>Road Maintenance</option><option>Waste Management</option><option>Streetlight</option>
              <option>Water Supply</option><option>Drainage</option><option>Other</option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-label" for="location">Location</label>
            <input class="form-control" id="location" name="location" maxlength="180" required placeholder="Sector, street, or landmark">
          </div>
          <div class="mb-4">
            <label class="form-label" for="description">Description</label>
            <textarea class="form-control" id="description" name="description" rows="4" maxlength="4000" required placeholder="Describe the issue and its impact..."></textarea>
            <div class="form-text">Maximum 4,000 characters.</div>
          </div>
          <button class="btn btn-urban w-100" type="submit"><span aria-hidden="true">+</span> Submit complaint</button>
        </form>
      </div>
    </section>

    <section class="col-xl-8 col-lg-7" aria-labelledby="complaints-title">
      <div class="panel complaints-panel">
        <div class="panel-heading table-heading">
          <div><span class="section-kicker">LIVE QUEUE</span><h2 id="complaints-title">Recent complaints</h2><p class="panel-intro mb-0">Database-backed reports, newest first.</p></div>
          <a class="btn btn-refresh" href="<%= request.getContextPath() %>/complaints"><span aria-hidden="true">&#8635;</span> Refresh</a>
        </div>
        <% if (complaints.isEmpty()) { %>
          <div class="empty-state">
            <div class="empty-icon" aria-hidden="true">&#10003;</div>
            <h3>No complaints yet</h3>
            <p>When a resident submits a report, it will appear here for tracking.</p>
          </div>
        <% } else { %>
          <div class="table-responsive">
            <table class="table complaints-table align-middle">
              <thead><tr><th scope="col">Complaint</th><th scope="col">Category &amp; location</th><th scope="col">Status</th><th scope="col" class="update-column">Update</th></tr></thead>
              <tbody>
              <% for (Complaint complaint : complaints) {
                   String statusClass = "Resolved".equals(complaint.getStatus()) ? "resolved" : ("In Progress".equals(complaint.getStatus()) ? "progress" : "pending"); %>
                <tr>
                  <td class="complaint-cell"><span class="complaint-id">REPORT #<%= complaint.getId() %></span><div class="complaint-title"><%= esc(complaint.getTitle()) %></div><p class="complaint-description"><%= esc(complaint.getDescription()) %></p></td>
                  <td><div class="category-name"><%= esc(complaint.getCategory()) %></div><div class="location-name"><span aria-hidden="true">&#9679;</span> <%= esc(complaint.getLocation()) %></div></td>
                  <td><span class="status <%= statusClass %>"><span class="status-dot" aria-hidden="true"></span><%= esc(complaint.getStatus()) %></span></td>
                  <td class="update-cell"><form method="post" action="<%= request.getContextPath() %>/complaints" class="status-form">
                    <input type="hidden" name="action" value="status"><input type="hidden" name="id" value="<%= complaint.getId() %>"><input type="hidden" name="csrfToken" value="<%= esc(csrfToken) %>">
                    <label class="visually-hidden" for="status-<%= complaint.getId() %>">Status for <%= esc(complaint.getTitle()) %></label>
                    <select class="form-select form-select-sm" id="status-<%= complaint.getId() %>" name="status">
                      <option <%= "Pending".equals(complaint.getStatus()) ? "selected" : "" %>>Pending</option>
                      <option <%= "In Progress".equals(complaint.getStatus()) ? "selected" : "" %>>In Progress</option>
                      <option <%= "Resolved".equals(complaint.getStatus()) ? "selected" : "" %>>Resolved</option>
                    </select><button class="btn btn-save" type="submit">Save</button>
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
</main>
<footer class="app-footer"><div class="container">UrbanSense <span>&middot;</span> Smart City Complaint Management</div></footer>
</body>
</html>
