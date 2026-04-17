# GestUser

Application web de **gestion des utilisateurs** (CRUD) développée en Jakarta EE 6.0 avec une architecture MVC Servlet-JSP, une couche service, un système d'authentification et une base de données MySQL.

---

## Technologies

| Couche | Technologie |
|--------|-------------|
| Backend | Jakarta EE 6.0 — Servlets & Filters & JSP |
| Base de données | MySQL 8.0 (via Docker) |
| Accès données | JDBC (PreparedStatement) |
| Frontend | CSS custom (design flat), JSTL 2.0 |
| Serveur | Apache Tomcat 10.1 |
| Java | Java 17 |

---

## Architecture MVC

```
Client HTTP
    │
    ▼
AuthenticationFilter  ◄── vérifie la session à chaque requête
    │
    ▼
Servlet (Contrôleur)
    │          │
    ▼          ▼
Service      JSP (Vue)
    │
    ▼
UserDao (JDBC)
    │
    ▼
MySQL
```

---

## Structure du projet

```
gestuser/
├── src/main/java/
│   ├── beans/
│   │   └── User.java                   # Entité métier
│   ├── doa/
│   │   └── UserDao.java                # Accès base de données (JDBC)
│   ├── service/
│   │   ├── UserService.java            # Logique CRUD
│   │   └── AuthenticationService.java  # Vérification des identifiants
│   ├── form/
│   │   ├── AbstractUserForm.java       # Base commune des formulaires
│   │   ├── AddUserForm.java            # Formulaire ajout + validation
│   │   └── UpdateUserForm.java         # Formulaire modification + validation
│   ├── mapper/
│   │   └── UserMapper.java             # Conversion Form → Bean
│   ├── filter/
│   │   └── AuthenticationFilter.java   # Filtre de sécurité (@WebFilter("/*"))
│   └── servlets/
│       ├── LoginServlet.java           # GET+POST /login
│       ├── LogoutServlet.java          # GET /logout
│       ├── RegisterServlet.java        # GET+POST /register
│       ├── ListUser.java               # GET /list
│       ├── AddUser.java                # GET+POST /add
│       ├── editUser.java               # GET+POST /edit
│       └── DeleteUser.java             # GET /delete
├── src/main/webapp/
│   ├── WEB-INF/
│   │   ├── header.jsp                  # Layout — sidebar + topbar
│   │   ├── footer.jsp                  # Layout — fermeture
│   │   ├── login.jsp                   # Page de connexion
│   │   ├── register.jsp                # Page d'inscription
│   │   ├── listerUtilisateurs.jsp      # Tableau des utilisateurs
│   │   ├── ajout.jsp                   # Formulaire ajout
│   │   ├── edit.jsp                    # Formulaire modification
│   │   └── web.xml
│   ├── css/
│   │   └── global.css
│   └── index.jsp                       # Dashboard
├── docker-compose.yml                  # MySQL sur Docker
├── init.sql                            # Schéma + données initiales
└── README.md
```

---

## Fonctionnalités

- Authentification (connexion / déconnexion / inscription)
- Protection de toutes les pages par filtre de session
- CRUD complet des utilisateurs
- Login unique — validation applicative + contrainte `UNIQUE` en base
- Validation des formulaires côté serveur avec retour d'erreur
- Persistance MySQL via Docker

---

## Installation

### Prérequis

- Java 17
- Eclipse IDE for Enterprise Java (2023+)
- Apache Tomcat 10.1
- Docker Desktop
- `mysql-connector-j-8.x.x.jar` dans `apache-tomcat-10.1.x/lib/`

### 1. Cloner le projet

```bash
git clone https://github.com/lescientifiquendoye/gestuser.git
cd gestuser
```

### 2. Démarrer MySQL avec Docker

```bash
docker compose up -d
```

La base `gestuser` est créée automatiquement avec 5 utilisateurs de test.

### 3. Importer dans Eclipse

1. **File → Import → Existing Projects into Workspace**
2. Sélectionnez le dossier du projet
3. **Project → Clean → OK**

### 4. Lancer l'application

1. Clic droit sur le projet → **Run As → Run on Server**
2. Sélectionnez Tomcat 10.1
3. Ouvrez : [http://localhost:9090/gestuser/](http://localhost:9090/gestuser/)

---

## Base de données

| Paramètre | Valeur |
|-----------|--------|
| Hôte | `localhost:3306` |
| Base | `gestuser` |
| Utilisateur | `gestuser` |
| Mot de passe | `gestuser123` |

```sql
CREATE TABLE users (
    id       INT AUTO_INCREMENT PRIMARY KEY,
    nom      VARCHAR(100) NOT NULL,
    prenom   VARCHAR(100) NOT NULL,
    login    VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL
);
```

---

## Routes

| Méthode | URL | Description |
|---------|-----|-------------|
| GET | `/login` | Page de connexion |
| POST | `/login` | Traitement des identifiants |
| GET | `/logout` | Déconnexion |
| GET | `/register` | Page d'inscription |
| POST | `/register` | Création de compte |
| GET | `/` | Dashboard |
| GET | `/list` | Liste des utilisateurs |
| GET | `/add` | Formulaire d'ajout |
| POST | `/add` | Créer un utilisateur |
| GET | `/edit?id=X` | Formulaire de modification |
| POST | `/edit` | Modifier un utilisateur |
| GET | `/delete?id=X` | Supprimer un utilisateur |

---

## Sécurité

| Mesure | Détail |
|--------|--------|
| Session | `currentUser` stocké en `HttpSession` |
| Filtre global | `AuthenticationFilter` sur toutes les URLs |
| Unicité login | Validation applicative + contrainte SQL `UNIQUE` |
| Anti-injection SQL | `PreparedStatement` avec paramètres liés |
| Pages protégées | JSP dans `WEB-INF/` (non accessibles directement) |


---

## Auteur

**Moussa Ndoye** — DIC 3, École Supérieure Polytechnique (ESP)
