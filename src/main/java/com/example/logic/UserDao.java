package com.example.logic;

public interface UserDao {
    // 假设这个方法去数据库查名字
    String findNameById(int id);
}