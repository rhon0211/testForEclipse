package com.example.logic;

public class UserService {
    
    private UserDao userDao; // 依赖项

    // 【关键点】构造函数注入
    // 我们要求外部把 userDao 传进来，而不是自己在内部 new。
    // 这让测试类有机会把“假的 DAO”塞进来。
    public UserService(UserDao userDao) {
        this.userDao = userDao;
    }

    public String getWelcomeMessage(int userId) {
        // 调用接口查名字
        String name = this.userDao.findNameById(userId);
        
        // 业务逻辑判断
        if (name == null) {
            return "Hello, Guest";
        } else {
            return "Hello, " + name;
        }
    }
}