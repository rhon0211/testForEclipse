package com.example.logic;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
//zz合适一个
//适一个he'shi'yi'gezzzhe'sh

	@Test
    void testAdd() {
        // 1. 准备：创建一个计算器对象
        Calculator calc = new Calculator();
        
        // 2. 执行：让它算 2 + 3
        int result = calc.add(2, 3);
        
        // 3. 验证：不管它实际上算出来是多少，必须是 5 才算通过
        assertEquals(5, result);
    }
}
