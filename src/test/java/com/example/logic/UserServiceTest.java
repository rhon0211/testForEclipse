package com.example.logic;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*; // 1. 引入 Mockito 静态方法

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

// 2. 启用 Mockito 扩展 (JUnit 5 必须加)
@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    // 3. @Mock: 创建一个假的 UserDao
    // 它看起来像 UserDao，但里面全是空的，什么都不做
    @Mock
    private UserDao mockDao;

    // 4. @InjectMocks: 创建我们要测的 UserService
    // 并自动把上面的 mockDao 塞到它的构造函数里
    @InjectMocks
    private UserService userService;

    @Test
    void testFound() {
        // --- Arrange (剧本) ---
        // 告诉假对象：当有人查 ID 100 时，你就返回 "Tanaka"
        when(mockDao.findNameById(100)).thenReturn("Tanaka");

        // --- Act (执行) ---
        String result = userService.getWelcomeMessage(100);

        // --- Assert (验证) ---
        assertEquals("Hello, Tanaka", result);
    }

    @Test
    void testNotFound() {
        // --- Arrange (剧本) ---
        // 告诉假对象：查 ID 999 时，返回 null (模拟数据库没查到)
        when(mockDao.findNameById(999)).thenReturn(null);

        // --- Act (执行) ---
        String result = userService.getWelcomeMessage(999);

        // --- Assert (验证) ---
        assertEquals("Hello, Guest", result);
    }
}