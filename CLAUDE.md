# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

**GestUser** is a Jakarta EE 6.0 web application for user management (CRUD), built with classic Servlet-JSP MVC architecture and deployed on Apache Tomcat 10.1.

## Build & Run

This is an **Eclipse IDE project** — there is no Maven (`pom.xml`) or Ant (`build.xml`). Build and deployment are managed through Eclipse:

- **Build**: Eclipse compiles sources from `src/main/java/` to `build/classes/`
- **Deploy**: Right-click project → Run As → Run on Server (Tomcat 10.1)
- **Dependencies**: All JARs are bundled in `src/main/webapp/WEB-INF/lib/`

To deploy manually, package as a WAR and drop into Tomcat's `webapps/` directory.

## Architecture

**Request flow**: `Client → Servlet (Controller) → UserDao (Model) → JSP (View)`

### Layers

| Layer | Package/Location | Key Classes |
|-------|-----------------|-------------|
| Model | `src/main/java/model/` | `User` — POJO with id, nom, prenom, login, password |
| DAO | `src/main/java/doa/` | `UserDao` — static class, in-memory ArrayList storage |
| Controllers | `src/main/java/servlets/` | `ListUser`, `AddUser`, `editUser`, `DeleteUser` |
| Views | `src/main/webapp/WEB-INF/*.jsp` | `listerUtilisateurs.jsp`, `ajout.jsp`, `edit.jsp` |
| Layout | `WEB-INF/header.jsp`, `footer.jsp` | Shared sidebar + layout wrapper |

### URL Mappings (`@WebServlet` annotations take precedence over `web.xml`)

| Servlet | URL |
|---------|-----|
| `ListUser` | `/list` |
| `AddUser` | `/add` |
| `editUser` | `/edit` |
| `DeleteUser` | `/delete` |

### Data Persistence

`UserDao` uses a **static in-memory `ArrayList`** — data is pre-seeded with 5 users at startup and does not persist across Tomcat restarts. There is no database connection.

## Technology Stack

- **Jakarta EE 6.0** (namespace: `jakarta.servlet.*`, not `javax.servlet.*`)
- **Java 17**, Tomcat 10.1
- **JSTL 2.0** for JSP template logic (`<c:forEach>`, etc.)
- **Custom CSS** with CSS variables — no Bootstrap or external UI framework
- Font: Poppins; primary color: `#435ebe`

## Key Conventions

- Servlets handle both GET (render form / list) and POST (process submission) in the same class
- Views are forwarded to via `RequestDispatcher.forward()`, not redirected — request attributes carry data to JSPs
- JSP files live inside `WEB-INF/` (not directly accessible by URL)
- Delete action uses a GET request with an `id` query parameter; JavaScript confirms before navigating
