package form;

import doa.UserDao;

public class UpdateUserForm extends AbstractUserForm {

    private int id;

    public int getId()       { return id; }
    public void setId(int id){ this.id = id; }

    @Override
    public boolean isValid() {
        if (isBlank(nom) || isBlank(prenom) || isBlank(login) || isBlank(password)) {
            error = "Tous les champs sont obligatoires.";
            return false;
        }
        if (UserDao.loginExistsForOther(login.trim(), id)) {
            error = "Ce login est déjà utilisé par un autre utilisateur.";
            return false;
        }
        return true;
    }
}
