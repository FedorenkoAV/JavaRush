package com.javarush.task.task36.task3608.model;
/*
 * ModelData это объект, который будет хранить необходимые данные для отображения на клиенте.
 * Залогиненный пользователь будет храниться в специальном объекте - Модели.
 * Объект, который содержит в себе данные, необходимые для отображения информации на клиенте, называется Моделью.
 * Также этот объект Модель содержит ссылки на все необходимые сервисы.
 */

import com.javarush.task.task36.task3608.bean.User;

import java.util.List;

public class ModelData {

    private List<User> users;
    private User activeUser;
    private boolean displayDeletedUserList;

    public List<User> getUsers() {
        return users;
    }

    public void setUsers(List<User> users) {
        this.users = users;
    }

    public User getActiveUser() {
        return activeUser;
    }

    public void setActiveUser(User activeUser) {
        this.activeUser = activeUser;
    }

    public boolean isDisplayDeletedUserList() {
        return displayDeletedUserList;
    }

    public void setDisplayDeletedUserList(boolean displayDeletedUserList) {
        this.displayDeletedUserList = displayDeletedUserList;
    }
}
















