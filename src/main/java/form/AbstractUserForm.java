package form;

public abstract class AbstractUserForm {

    protected String nom;
    protected String prenom;
    protected String login;
    protected String password;
    protected String error;

    public String getNom()      { return nom; }
    public String getPrenom()   { return prenom; }
    public String getLogin()    { return login; }
    public String getPassword() { return password; }
    public String getError()    { return error; }

    public void setNom(String nom)          { this.nom = nom; }
    public void setPrenom(String prenom)    { this.prenom = prenom; }
    public void setLogin(String login)      { this.login = login; }
    public void setPassword(String password){ this.password = password; }

    protected boolean isBlank(String s) {
        return s == null || s.isBlank();
    }

    public abstract boolean isValid();
}
