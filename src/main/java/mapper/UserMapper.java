package mapper;

import form.AddUserForm;
import form.UpdateUserForm;
import beans.User;

public class UserMapper {

    public static User toUser(AddUserForm form) {
        return new User(
            0,
            form.getNom().trim(),
            form.getPrenom().trim(),
            form.getLogin().trim(),
            form.getPassword()
        );
    }

    public static User toUser(UpdateUserForm form) {
        return new User(
            form.getId(),
            form.getNom().trim(),
            form.getPrenom().trim(),
            form.getLogin().trim(),
            form.getPassword()
        );
    }
}
