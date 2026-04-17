package beans;

public class User {

    private int    id;
    private String nom;
    private String prenom;
    private String login;
    private String password;

    public User() {}

    public User(int id, String nom, String prenom, String login, String password) {
        this.id       = id;
        this.nom      = nom;
        this.prenom   = prenom;
        this.login    = login;
        this.password = password;
    }

    public int    getId()       { return id; }
    public String getNom()      { return nom; }
    public String getPrenom()   { return prenom; }
    public String getLogin()    { return login; }
    public String getPassword() { return password; }

    public void setId(int id)             { this.id = id; }
    public void setNom(String nom)        { this.nom = nom; }
    public void setPrenom(String prenom)  { this.prenom = prenom; }
    public void setLogin(String login)    { this.login = login; }
    public void setPassword(String pass)  { this.password = pass; }
}
