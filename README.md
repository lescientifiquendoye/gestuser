# GestUser 👥

Application web de **gestion des utilisateurs** (CRUD) développée en Jakarta EE 6.0 avec une architecture MVC Servlet-JSP et une base de données MySQL.

---

## 📸 Aperçu

| Dashboard | Liste des utilisateurs | Formulaire |
|-----------|----------------------|------------|
| Statistiques en temps réel | Tableau avec avatars | Validation côté serveur |

---

## 🚀 Technologies

| Couche | Technologie |
|--------|-------------|
| Backend | Jakarta EE 6.0 — Servlets & JSP |
| Base de données | MySQL 8.0 (via Docker) |
| Accès données | JDBC (PreparedStatement) |
| Frontend | CSS custom, JSTL 2.0 |
| Serveur | Apache Tomcat 10.1 |
| Java | Java 17 |

---

## 📁 Structure du projet

```
gestuser/
├── src/main/java/
│   ├── model/
│   │   └── User.java              # Entité utilisateur
│   ├── doa/
│   │   └── UserDao.java           # Accès base de données (JDBC)
│   └── servlets/
│       ├── ListUser.java          # GET /list
│       ├── AddUser.java           # GET+POST /add
│       ├── editUser.java          # GET+POST /edit
│       └── DeleteUser.java        # GET /delete
├── src/main/webapp/
│   ├── WEB-INF/
│   │   ├── header.jsp             # Layout — sidebar + topbar
│   │   ├── footer.jsp             # Layout — scripts + fermeture
│   │   ├── listerUtilisateurs.jsp # Page liste
│   │   ├── ajout.jsp              # Formulaire ajout
│   │   ├── edit.jsp               # Formulaire modification
│   │   └── web.xml
│   ├── css/
│   │   └── global.css
│   └── index.jsp                  # Dashboard
├── docker-compose.yml             # MySQL sur Docker
├── init.sql                       # Schéma + données initiales
└── README.md
```

---

## ⚙️ Installation

### Prérequis
- Java 17
- Eclipse IDE for Enterprise Java (2023+)
- Apache Tomcat 10.1
- Docker Desktop

### 1. Cloner le projet

```bash
git clone https://github.com/votre-utilisateur/gestuser.git
cd gestuser
```

### 2. Démarrer MySQL avec Docker

```bash
docker compose up -d
```

La base `gestuser` est créée automatiquement avec 5 utilisateurs de test.

### 3. Ajouter le connecteur MySQL

Téléchargez [mysql-connector-j](https://dev.mysql.com/downloads/connector/j/) et placez le `.jar` dans :

```
apache-tomcat-10.1.x/lib/
```

### 4. Importer dans Eclipse

1. **File → Import → Existing Projects into Workspace**
2. Sélectionnez le dossier du projet
3. **Project → Clean → OK**

### 5. Lancer l'application

1. Clic droit sur le projet → **Run As → Run on Server**
2. Sélectionnez Tomcat 10.1
3. Ouvrez : [http://localhost:9090/gestuser/](http://localhost:9090/gestuser/)

---

## 🗄️ Base de données

| Paramètre | Valeur |
|-----------|--------|
| Hôte | `localhost:3306` |
| Base | `gestuser` |
| Utilisateur | `gestuser` |
| Mot de passe | `gestuser123` |

### Schéma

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

## 🔗 Routes

| Méthode | URL | Description |
|---------|-----|-------------|
| GET | `/` | Dashboard |
| GET | `/list` | Liste des utilisateurs |
| GET | `/add` | Formulaire d'ajout |
| POST | `/add` | Créer un utilisateur |
| GET | `/edit?id=` | Formulaire de modification |
| POST | `/edit` | Modifier un utilisateur |
| GET | `/delete?id=` | Supprimer un utilisateur |

---

## ✅ Fonctionnalités

- ✔️ CRUD complet des utilisateurs
- ✔️ Login unique (validation application + contrainte BDD)
- ✔️ Validation des champs côté serveur
- ✔️ Persistance MySQL via Docker
- ✔️ Interface moderne avec sidebar, avatars et statistiques

---

## 👤 Auteur

**Moussa** — Étudiant DIC 3, École Supérieure Polytechnique (ESP)
