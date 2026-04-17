package service;

import doa.UserDao;
import form.AddUserForm;
import form.UpdateUserForm;
import mapper.UserMapper;
import beans.User;

import java.util.List;

public class UserService {

    public static List<User> getAllUsers() {
        return UserDao.getAll();
    }

    public static User getUserById(int id) {
        return UserDao.getById(id);
    }

    public static void addUser(AddUserForm form) {
        UserDao.add(UserMapper.toUser(form));
    }

    public static void updateUser(UpdateUserForm form) {
        UserDao.update(UserMapper.toUser(form));
    }

    public static void deleteUser(int id) {
        UserDao.delete(id);
    }
}
