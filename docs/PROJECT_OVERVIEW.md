# Project overview

## Problem
Residents encounter civic issues such as waste collection delays, damaged roads, and faulty streetlights. A simple digital record can help organize these issues.

## Proposed solution
UrbanSense offers a basic web dashboard for registering complaints, viewing all complaints, and updating their status.

## Request flow
Browser form → `UrbanSenseServlet` → `ComplaintDAO` → `DBConnection` / JDBC → MySQL → dashboard response.

## Database fields
- `id`: auto-increment primary key
- `title`: complaint title
- `category`: issue category
- `description`: details
- `location`: reported location
- `status`: Pending, In Progress, Resolved
- `created_at`, `updated_at`: timestamps

## Current scope
This package is a starter academic prototype. It does not implement authentication, role-based access, email/SMS notifications, maps, AI, or IoT. Those should be described as future scope, not current features.
