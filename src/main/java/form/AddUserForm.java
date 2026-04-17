package form;

import doa.UserDao;

public class AddUserForm extends AbstractUserForm {

    @Override
    public boolean isValid() {
        if (isBlank(nom) || isBlank(prenom) || isBlank(login) || isBlank(password)) {
            error = "Tous les champs sont obligatoires.";
            return false;
        }
        if (UserDao.loginExists(login.trim())) {
            error = "Ce login est déjà utilisé. Veuillez en choisir un autre.";
            return false;
        }
        return true;
    }
}
