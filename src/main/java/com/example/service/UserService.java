package com.example.service;

import com.example.dao.AddressDao;
import com.example.dao.UserDao;
import com.example.model.Address;
import com.example.model.User;

import java.util.List;
import java.util.UUID;

public class UserService {

    private final UserDao userDao = new UserDao();
    private final AddressDao addressDao = new AddressDao();

    // 🔹 создание таблиц
    public void initTables() {
        userDao.createTable();
        addressDao.createAddressTable();
    }

    // 🔹 создать пользователя с адресом
    public void createUserWithAddress(User user, Address address) {
        userDao.save(user);

        // связываем адрес с пользователем
        address.setUserId(user.getId());

        addressDao.saveAddress(address);
    }

    // 🔹 удалить пользователя по id
    public void deleteUser(UUID id) {
        userDao.deleteById(id);
    }

    // 🔹 удалить пользователя вместе с адресом
    public void deleteUserWithAddress(UUID id) {
        addressDao.deleteByUserId(id); // сначала адрес
        userDao.deleteById(id);        // потом пользователь
    }

    // 🔹 удалить всех пользователей (и адреса)
    public void deleteAll() {
        userDao.deleteAll();
    }

    // 🔹 получить всех пользователей
    public List<User> findAll() {
        return userDao.findAll();
    }

    // 🔹 найти пользователя по id
    public User findById(UUID id) {
        return userDao.findById(id);
    }

    // 🔹 обновить пользователя
    public void update(User user) {
        userDao.update(user);
    }

    // 🔹 найти пользователей по дому
    public List<User> findUsersByHouse(int house) {
        return userDao.findUsersByHouse(house);
    }
    public List<User> findAllWithAddress() {
        return userDao.findAllWithAddress();
    }
}