package service;

import doa.UserDao;
import beans.User;

public class AuthenticationService {

    /**
     * Vérifie les identifiants et retourne l'utilisateur si valides, null sinon.
     */
    public static User authenticate(String login, String password) {
        if (login == null || login.isBlank() || password == null || password.isBlank()) {
            return null;
        }
        User user = UserDao.getByLogin(login.trim());
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }
}
